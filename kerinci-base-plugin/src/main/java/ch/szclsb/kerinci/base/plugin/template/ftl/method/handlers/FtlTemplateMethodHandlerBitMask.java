package ch.szclsb.kerinci.base.plugin.template.ftl.method.handlers;

import ch.szclsb.kerinci.base.api.BitMask;
import ch.szclsb.kerinci.base.plugin.template.FunctionsTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.StructTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.TypeTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.FtlTemplateMethodExtensionLibFunc;
import ch.szclsb.kerinci.base.plugin.template.ftl.method.FtlTemplateMethodExtensionStructField;

// move string to templates?
public class FtlTemplateMethodHandlerBitMask<T extends BitMask<?>> implements FtlTemplateMethodExtensionStructField, FtlTemplateMethodExtensionLibFunc {
    private final String bitMaskClass;

    public FtlTemplateMethodHandlerBitMask(String bitMaskClass) {
        this.bitMaskClass = bitMaskClass;
    }

    @Override
    public String readField(StructTemplateDefinition.Field field) {
        return "new %s<>(pSegment.get(%s, %d))".formatted(
                bitMaskClass,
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
        return "new %s<>((int) %s)".formatted(
                bitMaskClass,
                varName
        );
    }

    @Override
    public String nativeParam(FunctionsTemplateDefinition.Function.Param param) {
        return "%s.getValue()" .formatted(param.name());
    }
}
