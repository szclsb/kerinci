package ch.szclsb.kerinci.base.plugin.template.ftl.methods.structs;


import ch.szclsb.kerinci.base.plugin.template.StructTemplateDefinition;
import ch.szclsb.kerinci.base.plugin.template.ftl.methods.FtlTemplateMethodExtraArgParser;
import freemarker.template.TemplateModelException;

public interface FtlTemplateMethodStructFieldFunction<T> {
    T apply(StructTemplateDefinition.Field field, FtlTemplateMethodStructField templateMethodStructField, FtlTemplateMethodExtraArgParser extraArgParser) throws TemplateModelException;
}
