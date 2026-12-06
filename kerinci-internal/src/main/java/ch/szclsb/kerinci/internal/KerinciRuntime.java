package ch.szclsb.kerinci.internal;

import ch.szclsb.kerinci.base.api.Runtime;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;

public class KerinciRuntime implements Runtime {
    private static final SymbolLookup loader = SymbolLookup.loaderLookup();
    private static final Linker linker = Linker.nativeLinker();

    public KerinciRuntime(String dllPath) {
        System.load("D:/Projects/kerinci/kerinci-internal/target-native/Debug/Kerinci.dll");  //FIXME
    }

    public MethodHandle linkMethod(String name, FunctionDescriptor functionDescriptor) {
        var symbol = loader.find(name).orElseThrow(() -> new UnsatisfiedLinkError("unable to find symbol " + name));
        return linker.downcallHandle(symbol, functionDescriptor);
    }
}
