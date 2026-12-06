package ch.szclsb.kerinci.base.api;

import java.lang.foreign.FunctionDescriptor;
import java.lang.invoke.MethodHandle;

public interface Runtime {
    MethodHandle linkMethod(String name, FunctionDescriptor functionDescriptor);
}
