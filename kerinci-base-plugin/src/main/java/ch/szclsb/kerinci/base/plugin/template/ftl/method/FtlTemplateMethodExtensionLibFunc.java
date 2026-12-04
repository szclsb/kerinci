package ch.szclsb.kerinci.base.plugin.template.ftl.method;

import ch.szclsb.kerinci.base.plugin.template.FunctionsTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.TypeTemplateDefinition;

public interface FtlTemplateMethodExtensionLibFunc {
    String nativeReturn(TypeTemplateDefinition type, String varName);

    String nativeParam(FunctionsTemplateDefinition.Function.Param param);
}
