package ch.szclsb.kerinci.base.plugin.libc.mapper;

import ch.szclsb.kerinci.base.plugin.libc.LibcContext;
import ch.szclsb.kerinci.base.plugin.libc.ast.LibcCursor;
import ch.szclsb.kerinci.base.plugin.libc.ast.LibcType;
import ch.szclsb.kerinci.base.plugin.template.FunctionsTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.TypeTemplateDefinition;
import org.apache.maven.plugin.logging.Log;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LibcFunctionsParser implements LibcLibraryParser {
    @FunctionalInterface
    public interface ElaboratedResolver {
        TypeTemplateDefinition get(int level) throws IOException;
    }

    private final Log logger;
    private final String functionPrefix;

    public LibcFunctionsParser(Log logger, String functionPrefix) {
        this.logger = logger;
        this.functionPrefix = functionPrefix;
    }


    private static TypeTemplateDefinition getType(int level, LibcType type, ElaboratedResolver resolver) throws IOException {
        return switch (type.getKind()) {
            case LibcType.KIND_POINTER ->  TypeTemplateDefinition.ADDRESS;  // FIXME   getType(level + 1, type.getRef(), resolver);
            case LibcType.KIND_ELABORATED -> resolver.get(level);
            case LibcType.KIND_VOID -> level > 0 ? TypeTemplateDefinition.UNKNOWN : TypeTemplateDefinition.VOID;
            case LibcType.KIND_INT -> level > 0 ? TypeTemplateDefinition.UNKNOWN : TypeTemplateDefinition.INT;
            case LibcType.KIND_FLOAT -> level > 0 ? TypeTemplateDefinition.UNKNOWN : TypeTemplateDefinition.FLOAT;
            case LibcType.KIND_CHAR -> TypeTemplateDefinition.STRING;
            default -> throw new IllegalArgumentException("Unknown libc type: " + type.getKind());
        };
    }

    private static ElaboratedResolver resolver(LibcCursor cursor, LibcContext context) {
        return level -> {
            var e = cursor.getChildren().stream()
                    .filter(child -> LibcCursor.KIND_TYPEREF.equals(child.getKind()))
                    .findFirst()
                    .map(LibcCursor::getSpelling)
                    .orElse(null);
            if (e != null) {
                var decl = context.declare(e);
                if (decl != null) {
                    return TypeTemplateDefinition.ofDecl(decl);
                }
            }
            return null;
        };
    }

    private static TypeTemplateDefinition getArgType(LibcCursor cursor, LibcContext context) throws IOException {
        return getType(0, cursor.getType(), resolver(cursor, context));
    }

    private static TypeTemplateDefinition getReturnType(LibcCursor functionCursor, LibcContext context) throws IOException {
        return getType(0, functionCursor.getResultType(), resolver(functionCursor, context));
    }

    @Override
    public FunctionsTemplateDefinition parse(List<LibcCursor> functionCursors, LibcContext context) throws IOException {
        var functionDefinitions = new ArrayList<FunctionsTemplateDefinition.Function>();
        for (var functionCursor : functionCursors) {
            var publicFunctionName = functionCursor.getSpelling();
            var functionName = functionPrefix + publicFunctionName;
            logger.info("-- declaring function: %s".formatted(functionName));
            var returnType = getReturnType(functionCursor, context);
            var params = new ArrayList<FunctionsTemplateDefinition.Function.Param>();
            for (var childCursor : functionCursor.getChildren()) {
                if (LibcCursor.KIND_PARAMETER.equals(childCursor.getKind())) {
                    var paramName = childCursor.getSpelling();
                    logger.debug("---- resolving parameter: %s".formatted(paramName));
                    var javaType = getArgType(childCursor, context);
                    if (javaType != null) {
                        params.add(new FunctionsTemplateDefinition.Function.Param(paramName, javaType));
                    } else {
                        logger.warn("---- ignoring parameter %s, because resolved java type is null".formatted(paramName));
                    }
                }
            }
            functionDefinitions.add(new FunctionsTemplateDefinition.Function(
                    functionName,
                    "%sNative".formatted(publicFunctionName),
                    returnType == null ? TypeTemplateDefinition.UNKNOWN : returnType,
                    publicFunctionName,
                    params)
            );
        }
        return new FunctionsTemplateDefinition(functionDefinitions);
    }
}
