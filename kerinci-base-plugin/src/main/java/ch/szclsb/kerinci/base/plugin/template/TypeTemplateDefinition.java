package ch.szclsb.kerinci.base.plugin.template;

import ch.szclsb.kerinci.base.plugin.libc.LibcContext;
import ch.szclsb.kerinci.base.plugin.libc.ast.LibcCursor;

public record TypeTemplateDefinition(
        Kind kind,
        String javaType,
        String memoryLayout,
        long bytes
) {
    public enum Kind {
        PRIMITIVE,
        ENUM,
        BITMASK,
        STRING,
        ELABORATED,
        VOID
    }

    public static final TypeTemplateDefinition UNKNOWN = new TypeTemplateDefinition(Kind.PRIMITIVE, "Object /*FIXME*/", "ADDRESS", 8);
    public static final TypeTemplateDefinition VOID = new TypeTemplateDefinition(Kind.VOID, "void", null, 0);
    public static final TypeTemplateDefinition STRING = new TypeTemplateDefinition(Kind.STRING, "ForeignString", "ADDRESS", 8);
    public static final TypeTemplateDefinition ADDRESS = new TypeTemplateDefinition(Kind.PRIMITIVE, "MemorySegment /*FIXME*/", "ADDRESS", 8);
    public static final TypeTemplateDefinition BOOL = new TypeTemplateDefinition(Kind.PRIMITIVE, "boolean", "JAVA_BOOLEAN", 1);
    public static final TypeTemplateDefinition INT = new TypeTemplateDefinition(Kind.PRIMITIVE, "int", "JAVA_INT", 4);
    public static final TypeTemplateDefinition LONG = new TypeTemplateDefinition(Kind.PRIMITIVE, "long", "JAVA_LONG", 8);
    public static final TypeTemplateDefinition FLOAT = new TypeTemplateDefinition(Kind.PRIMITIVE, "float", "JAVA_FLOAT", 4);
    public static final TypeTemplateDefinition DOUBLE = new TypeTemplateDefinition(Kind.PRIMITIVE, "double", "JAVA_DOUBLE", 8);

    public static TypeTemplateDefinition ofDecl(LibcContext.Declaration declaration) {
        //FIXME function pointer;

        if (declaration.isPointer()) {
            return ADDRESS;  //FIXME
        }

        if (declaration.isFlag()) {
            return new TypeTemplateDefinition(
                    Kind.BITMASK,
                    "BitMask<%s>".formatted(declaration.javaType()),
                    declaration.javaLayout(),
                    declaration.bytes()
            );
        }

        var kind = declaration.cursorKind() == null ? Kind.PRIMITIVE : switch (declaration.cursorKind()) {
            case LibcCursor.KIND_ENUM -> Kind.ENUM;
            case LibcCursor.KIND_STRUCT -> Kind.ELABORATED;
            default -> Kind.PRIMITIVE;
        };
        return new TypeTemplateDefinition(kind, declaration.javaType(), declaration.javaLayout(), declaration.bytes());
    }
}
