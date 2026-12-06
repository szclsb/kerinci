package ch.szclsb.kerinci.internal;

import ch.szclsb.kerinci.base.api.ForeignString;

import java.lang.foreign.MemorySegment;
import java.lang.foreign.SegmentAllocator;

public class KerinciString implements ForeignString {
    private final MemorySegment pSegment;

    public KerinciString(MemorySegment pSegment) {
        this.pSegment = pSegment;
    }

    @Override
    public String getString() {
        return pSegment.getString(0);
    }

    @Override
    public MemorySegment getSegment() {
        return pSegment.asReadOnly();
    }

    public static KerinciString allocate(SegmentAllocator allocator, String value) {
        return new KerinciString(allocator.allocateFrom(value));
    }
}
