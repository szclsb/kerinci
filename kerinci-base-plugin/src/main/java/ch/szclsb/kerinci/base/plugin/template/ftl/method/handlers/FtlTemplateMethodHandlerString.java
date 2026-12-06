package ch.szclsb.kerinci.base.plugin.template.ftl.method.handlers;

import ch.szclsb.kerinci.base.api.ForeignString;
import ch.szclsb.kerinci.base.plugin.template.FunctionsTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.StructTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.TypeTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.FtlTemplateMethodExtensionLibFunc;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.FtlTemplateMethodExtensionStructField;

// move string to templates?
public class FtlTemplateMethodHandlerString<T extends ForeignString> implements FtlTemplateMethodExtensionStructField, FtlTemplateMethodExtensionLibFunc {
    private final String stringClass;

    public FtlTemplateMethodHandlerString(String stringClass) {
        this.stringClass = stringClass;
    }

    @Override
    public String readField(StructTemplateDefinition.Field field) {
        return "throw new UnsupportedOperationException()";  // ignore or copy memory
    }

    @Override
    public String writeField(StructTemplateDefinition.Field field, String varName) {
        return "throw new UnsupportedOperationException()";  // ignore or copy memory
    }

    @Override
    public String nativeReturn(TypeTemplateDefinition returnType, String varName) {
        return "new %s((MemorySegment) %s)".formatted(
                stringClass,
                varName
        );
    }

    @Override
    public String nativeParam(FunctionsTemplateDefinition.Function.Param param) {
        return "%1$s == null ? MemorySegment.NULL : %1$s.getSegment()" .formatted(param.name());
    }
}
