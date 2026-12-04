package ch.szclsb.kerinci.base.plugin.template.ftl.method;

import ch.szclsb.kerinci.base.plugin.template.StructTemplateDefinition;

public interface FtlTemplateMethodExtensionStructField {
    String readField(StructTemplateDefinition.Field field);

    String writeField(StructTemplateDefinition.Field field, String varName);
}
