package ch.szclsb.kerinci.base.plugin.libc.mapper;

import ch.szclsb.kerinci.base.plugin.libc.LibcContext;
import ch.szclsb.kerinci.base.plugin.libc.ast.LibcCursor;
import ch.szclsb.kerinci.base.plugin.template.ApiTemplateDefinition;

import java.io.IOException;
import java.util.List;

public interface LibcApiParser {
    ApiTemplateDefinition parse(List<LibcCursor> functionCursors, LibcContext context) throws IOException;
}
