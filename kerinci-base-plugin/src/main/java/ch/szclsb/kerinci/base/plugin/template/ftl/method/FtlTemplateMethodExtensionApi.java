package ch.szclsb.kerinci.base.plugin.template.ftl.method;

import ch.szclsb.kerinci.base.plugin.template.ApiTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.TypeTemplateDefinition;

public interface FtlTemplateMethodExtensionApi {
    String nativeReturn(TypeTemplateDefinition type, String varName);

    String nativeParam(ApiTemplateDefinition.Function.Param param);
}
