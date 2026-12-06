package ch.szclsb.kerinci.base.plugin.template.ftl.method.handlers;

import ch.szclsb.kerinci.base.plugin.template.FunctionsTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.StructTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.TypeTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.FtlTemplateMethodExtensionLibFunc;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.FtlTemplateMethodExtensionStructField;

// move string to templates?
public class FtlTemplateMethodHandlerElaborated implements FtlTemplateMethodExtensionStructField, FtlTemplateMethodExtensionLibFunc {
    @Override
    public String readField(StructTemplateDefinition.Field field) {
        return "new %s(pSegment.asSlice(%d, %s))".formatted(
                field.type().javaType(),
                field.offset(),
                field.type().memoryLayout()
        );
    }

    @Override
    public String writeField(StructTemplateDefinition.Field field, String varName) {
        return "throw new UnsupportedOperationException()";  // ignore or copy memory
    }

    @Override
    public String nativeReturn(TypeTemplateDefinition returnType, String varName) {
        return "new %s((MemorySegment) %s)".formatted(
                returnType.javaType(),
                varName
        );
    }

    @Override
    public String nativeParam(FunctionsTemplateDefinition.Function.Param param) {
        return "%1$s == null ? MemorySegment.NULL : %1$s.getSegment()" .formatted(param.name());
    }
}
