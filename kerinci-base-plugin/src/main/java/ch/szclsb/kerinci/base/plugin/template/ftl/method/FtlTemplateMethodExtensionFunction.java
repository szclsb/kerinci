package ch.szclsb.kerinci.base.plugin.template.ftl.method;


import freemarker.template.TemplateModelException;

public interface FtlTemplateMethodExtensionFunction<R, T, E> {
    R apply(T arg, E extension, FtlTemplateMethodExtraArgParser extraArgParser) throws TemplateModelException;
}
