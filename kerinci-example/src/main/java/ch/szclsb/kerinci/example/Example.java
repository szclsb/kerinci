package ch.szclsb.kerinci.example;

import ch.szclsb.kerinci.api.GLFW;
import ch.szclsb.kerinci.internal.KerinciRuntime;
import ch.szclsb.kerinci.internal.KerinciString;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

public class Example {
    static void main(String[] args) {
        var dllPath = args[0];  // safe args or property file
        var nativeSession = Arena.global();
        try (var appSession = Arena.ofConfined()) {
            var runtime = new KerinciRuntime(dllPath);
            var GLFW = new GLFW(runtime, nativeSession);
            var glfwInitState = GLFW.glfwInit();
            GLFW.glfwWindowHint(0x00022001, 0);  // Disable OpenGL  // fixme #define clang
            var windowTitle = KerinciString.allocate(appSession, "Kerinci Example Window");  //todo no implementation
            var window = GLFW.glfwCreateWindow(500, 350, windowTitle.getSegment(), MemorySegment.NULL, MemorySegment.NULL);

            while (GLFW.glfwWindowShouldClose(window) == 0) {
                GLFW.glfwPollEvents();
            }

//            var indices = vk.findQueueFamilies(window);
//            var swapchainSupport = vk.querySwapChainSupport(window);
//            try (var device = new KrcDevice(vk, indices);
//                 var swapchain = new Swapchain(device, window, indices, swapchainSupport, 2)
//            ) {
//                while (!window.shouldClose()) {
//                    glfw.pollEvents();
//
//                    //todo game loop
//                }
//            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
