package ch.szclsb.kerinci.base.plugin.template;

import java.util.List;
import java.util.OptionalLong;

public record StructTemplateDefinition(
        List<StructTemplateDefinition.Field> fields,
        SType sType,
        boolean enableBuilder
) implements TemplateDefinition {
    public record Field(
            String name,
            TypeTemplateDefinition type,
            long offset,
            long padding  // empty bytes between this field and field before. Used for ffm byte alignment
    ) {
    }

    public record SType(
            Field field,
            String enumName,
            String value
    ) {
    }

    @Override
    public OptionalLong javaObjectBytes() {
        return fields.stream()
                .mapToLong(field -> field.type().bytes() + field.padding())
                .reduce(Long::sum);
    }
}

