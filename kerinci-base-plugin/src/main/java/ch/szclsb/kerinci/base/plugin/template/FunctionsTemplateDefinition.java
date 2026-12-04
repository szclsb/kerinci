package ch.szclsb.kerinci.base.plugin.template;

import ch.szclsb.kerinci.base.plugin.template.ftl.TypeTemplateDefinition;

import java.util.List;
import java.util.OptionalLong;

public record FunctionsTemplateDefinition(
    List<Function> functions
) implements TemplateDefinition {
    public record Function(
            String nativeMethod,
            String handleName,
            TypeTemplateDefinition returnType,
            String methodName,
            List<Param> methodParams
    ) {
        public record Param(String name, TypeTemplateDefinition type) {
        }
    }

    @Override
    public OptionalLong javaObjectBytes() {
        return OptionalLong.empty();
    }
}
