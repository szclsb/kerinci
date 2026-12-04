package ch.szclsb.kerinci.base.plugin.template;

import ch.szclsb.kerinci.base.plugin.libc.LibcContext;

public record TypeTemplateDefinition(String javaType, String memoryLayout, long bytes) {
    public static final TypeTemplateDefinition UNKNOWN = new TypeTemplateDefinition("Object /*FIXME*/", "ADDRESS", 8);
    public static final TypeTemplateDefinition VOID = new TypeTemplateDefinition("void", null, 0);
    public static final TypeTemplateDefinition STRING = new TypeTemplateDefinition("String", "ADDRESS", 8);
    public static final TypeTemplateDefinition ADDRESS = new TypeTemplateDefinition("MemorySegment", "ADDRESS", 8);  // FIXME TYPESAFE
    public static final TypeTemplateDefinition BOOL = new TypeTemplateDefinition("boolean", "JAVA_BOOLEAN", 1);
    public static final TypeTemplateDefinition INT = new TypeTemplateDefinition("int", "JAVA_INT", 4);
    public static final TypeTemplateDefinition LONG = new TypeTemplateDefinition("long", "JAVA_LONG", 8);
    public static final TypeTemplateDefinition FLOAT = new TypeTemplateDefinition("float", "JAVA_FLOAT", 4);
    public static final TypeTemplateDefinition DOUBLE = new TypeTemplateDefinition("double", "JAVA_DOUBLE", 8);

    public static TypeTemplateDefinition ofDecl(LibcContext.Declaration declaration) {
        return new TypeTemplateDefinition(declaration.javaType(), declaration.javaLayout(), declaration.bytes());
    }
}
