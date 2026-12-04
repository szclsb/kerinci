package ch.szclsb.kerinci.base.plugin.template.ftl.method.handlers;

import ch.szclsb.kerinci.base.plugin.template.FunctionsTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.StructTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.TypeTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.FtlTemplateMethodExtensionLibFunc;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.FtlTemplateMethodExtensionStructField;

// move string to templates?
public class FtlTemplateMethodHandlerBitMask implements FtlTemplateMethodExtensionStructField, FtlTemplateMethodExtensionLibFunc {
    //TODO: fetch BitMask implementation name form external source

    @Override
    public String readField(StructTemplateDefinition.Field field) {
        return "new KerinciBitMask<>(pSegment.get(%s, %d))".formatted(
                field.type().memoryLayout(),
                field.offset()
        );
    }

    @Override
    public String writeField(StructTemplateDefinition.Field field, String varName) {
        return "pSegment.set(%s, %d, %s.getValue())".formatted(
                field.type().memoryLayout(),
                field.offset(),
                varName
        );
    }

    @Override
    public String nativeReturn(TypeTemplateDefinition returnType, String varName) {
        return "new %s((int) %s)".formatted(
                returnType.javaType(),
                varName
        );
    }

    @Override
    public String nativeParam(FunctionsTemplateDefinition.Function.Param param) {
        return "%s.getValue()" .formatted(param.name());
    }
}
