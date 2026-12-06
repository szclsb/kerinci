package ch.szclsb.kerinci.base.plugin.template.ftl;

import ch.szclsb.kerinci.base.api.BitMask;
import ch.szclsb.kerinci.base.api.ForeignString;
import ch.szclsb.kerinci.base.plugin.template.*;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.*;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.handlers.*;
import freemarker.cache.ClassTemplateLoader;
import freemarker.ext.beans.GenericObjectModel;
import freemarker.template.*;
import org.apache.maven.plugin.logging.Log;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class FtlTemplateFactory {
    public static final String templatePath = "templates/freemarker";
    public static final String templateFileNameEnum = "enum.ftl";
    public static final String templateFileNameStruct = "struct.ftl";
    public static final String templateFileNameLibrary = "library.ftl";

    private interface TemplateMethods<T extends FtlTemplateMethodExtensionStructField & FtlTemplateMethodExtensionLibFunc> {
        T get(TypeTemplateDefinition.Kind kind);
    }

    private final Log logger;
    private final Configuration configuration;
    private final TemplateMethods<?> templateMethods;

    public FtlTemplateFactory(Log logger,
                              String bitMaskClass,
                              String stringClass) {
        this.logger = logger;
        this.configuration = configure();

        var templateMethodPrimitive = new FtlTemplateMethodHandlerPrimitive();
        var templateMethodEnum = new FtlTemplateMethodHandlerEnum();
        var templateMethodBitMask = new FtlTemplateMethodHandlerBitMask<>(bitMaskClass);
        var templateMethodString = new FtlTemplateMethodHandlerString<>(stringClass);
        var templateMethodElaborated = new FtlTemplateMethodHandlerElaborated();
        this.templateMethods = kind -> switch (kind) {
            case TypeTemplateDefinition.Kind.PRIMITIVE -> templateMethodPrimitive;
            case TypeTemplateDefinition.Kind.ENUM -> templateMethodEnum;
            case TypeTemplateDefinition.Kind.BITMASK -> templateMethodBitMask;
            case TypeTemplateDefinition.Kind.STRING -> templateMethodString;
            case TypeTemplateDefinition.Kind.ELABORATED -> templateMethodElaborated;
            default -> null;
        };
    }

    private static Configuration configure() {
        try {
            var cfg = new Configuration(Configuration.VERSION_2_3_34);
            cfg.setTemplateLoader(new ClassTemplateLoader(FtlTemplateFactory.class.getClassLoader(), templatePath));
            cfg.setDefaultEncoding("UTF-8");
            return cfg;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private <T> TemplateWriter<T> createFileTemplateWriter(String templateFile) {
        return createFileTemplateWriter(templateFile, null);
    }

    private <T> TemplateWriter<T> createFileTemplateWriter(String templateFile, Map<String, ?> extensions) {
        return (packageName, className, definition, writer) -> {
            Map<String, Object> fileModel = extensions != null ? new HashMap<>(extensions) : new HashMap<>();
            fileModel.put("packageName", packageName);
            fileModel.put("className", className);
            fileModel.put("definition", definition);
            try {
                var template = configuration.getTemplate(templateFile);
                template.process(fileModel, writer);
            } catch (TemplateException e) {
                throw new IOException(e);
            }
        };
    }

    public TemplateWriter<EnumTemplateDefinition> createEnumTemplateWriter() {
        return createFileTemplateWriter(templateFileNameEnum);
    }

    private static String methodName(String prefix, String fieldName) {
        return prefix + Character.toUpperCase(fieldName.charAt(0)) + fieldName.substring(1);
    }

    private <T> TemplateMethodModelEx createTemplateMethodStructField(Class<T> argType,
                                                                      Function<T, TypeTemplateDefinition.Kind> kindFunction,
                                                                      FtlTemplateMethodExtensionFunction<?, T, FtlTemplateMethodExtensionStructField> function) {
        return createTemplateMethod(argType, (arg, extraArgParser) -> {
            var fieldTypeKind = kindFunction.apply(arg);
            var templateMethodStructField = templateMethods.get(fieldTypeKind);
            if (templateMethodStructField != null) {
                return function.apply(arg, templateMethodStructField, extraArgParser);
            } else {
                throw new TemplateModelException("unknown dtype " + fieldTypeKind);
            }
        });
    }

    private <T> TemplateMethodModelEx createTemplateMethodLibFunc(Class<T> argType,
                                                                  Function<T, TypeTemplateDefinition.Kind> kindFunction,
                                                                  FtlTemplateMethodExtensionFunction<?, T, FtlTemplateMethodExtensionLibFunc> function) {
        return createTemplateMethod(argType, (arg, extraArgParser) -> {
            var fieldTypeKind = kindFunction.apply(arg);
            var templateMethodLibFunc = templateMethods.get(fieldTypeKind);
            if (templateMethodLibFunc != null) {
                return function.apply(arg, templateMethodLibFunc, extraArgParser);
            } else {
                throw new TemplateModelException("unknown dtype " + fieldTypeKind);
            }
        });
    }

    private <T> TemplateMethodModelEx createTemplateMethod(Class<T> argType, FtlTemplateMethodFunction<T, ?> function) {
        return arguments -> {
            if (arguments.get(0) instanceof GenericObjectModel fieldModel
                    && argType.isAssignableFrom(fieldModel.getWrappedObject().getClass())) {
                var arg = argType.cast(fieldModel.getWrappedObject());
                var argParser = new FtlTemplateMethodExtraArgParser(arguments);
                return function.apply(arg, argParser);
            } else {
                throw new TemplateModelException("cannot create template method: Illegal arguments " + arguments + ", expected: " + argType);
            }
        };
    }

    public TemplateWriter<StructTemplateDefinition> createStrcutTemplateWriter() {
        var extensions = new HashMap<String, Object>();
        extensions.put("getter_method_name", createTemplateMethod(StructTemplateDefinition.Field.class, (field, _) ->
                methodName("get", field.name())));
        extensions.put("setter_method_name", createTemplateMethod(StructTemplateDefinition.Field.class, (field, _) ->
                methodName("set", field.name())));
        extensions.put("read_field", createTemplateMethodStructField(
                StructTemplateDefinition.Field.class,
                field -> field.type().kind(),
                (field, templateMethodStructField, _) -> templateMethodStructField.readField(field)
        ));
        extensions.put("write_field", createTemplateMethodStructField(
                StructTemplateDefinition.Field.class,
                field -> field.type().kind(),
                (field, templateMethodStructField, extraArgParser) -> {
                    var varName = extraArgParser.readString(1);
                    return templateMethodStructField.writeField(field, varName);
                }
        ));
        return createFileTemplateWriter(templateFileNameStruct, extensions);
    }

    public TemplateWriter<FunctionsTemplateDefinition> createLibraryTemplateWriter() {
        var extensions = new HashMap<String, Object>();
        extensions.put("native_return", createTemplateMethodLibFunc(
                TypeTemplateDefinition.class,
                TypeTemplateDefinition::kind,
                (returnType, templateMethodLibFunc, extraArgParser) -> {
                    var varName = extraArgParser.readString(1);
                    return templateMethodLibFunc.nativeReturn(returnType, varName);
                }));
        extensions.put("native_param", createTemplateMethodLibFunc(
                FunctionsTemplateDefinition.Function.Param.class,
                param -> param.type().kind(),
                (param, templateMethodLibFunc, _) -> templateMethodLibFunc.nativeParam(param)));
        return createFileTemplateWriter(templateFileNameLibrary, extensions);
    }
}
