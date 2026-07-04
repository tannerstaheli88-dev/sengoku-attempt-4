/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  org.lwjgl.Version
 *  org.lwjgl.glfw.GLFW
 *  org.lwjgl.glfw.GLFWErrorCallback
 *  org.lwjgl.glfw.GLFWErrorCallbackI
 *  org.lwjgl.glfw.GLFWVidMode
 *  org.lwjgl.system.MemoryUtil
 *  org.slf4j.Logger
 *  oshi.SystemInfo
 *  oshi.hardware.CentralProcessor
 */
package com.mojang.blaze3d.platform;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import org.lwjgl.Version;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWErrorCallbackI;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;

@ezb
public class GLX {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static String cpuInfo;

    public static String getOpenGLVersionString() {
        RenderSystem.assertOnRenderThread();
        if (GLFW.glfwGetCurrentContext() == 0L) {
            return "NO CONTEXT";
        }
        return GlStateManager._getString(7937) + " GL version " + GlStateManager._getString(7938) + ", " + GlStateManager._getString(7936);
    }

    public static int _getRefreshRate(fam $$0) {
        RenderSystem.assertOnRenderThread();
        long $$1 = GLFW.glfwGetWindowMonitor((long)$$0.j());
        if ($$1 == 0L) {
            $$1 = GLFW.glfwGetPrimaryMonitor();
        }
        GLFWVidMode $$2 = $$1 == 0L ? null : GLFW.glfwGetVideoMode((long)$$1);
        return $$2 == null ? 0 : $$2.refreshRate();
    }

    public static String _getLWJGLVersion() {
        return Version.getVersion();
    }

    /*
     * WARNING - void declaration
     */
    public static LongSupplier _initGlfw() {
        void $$4;
        fam.a(($$0, $$1) -> {
            throw new IllegalStateException(String.format(Locale.ROOT, "GLFW error before init: [0x%X]%s", $$0, $$1));
        });
        ArrayList $$02 = Lists.newArrayList();
        GLFWErrorCallback $$12 = GLFW.glfwSetErrorCallback(($$1, $$2) -> {
            String $$3 = $$2 == 0L ? "" : MemoryUtil.memUTF8((long)$$2);
            $$02.add(String.format(Locale.ROOT, "GLFW error during init: [0x%X]%s", $$1, $$3));
        });
        if (GLFW.glfwInit()) {
            LongSupplier $$22 = () -> (long)(GLFW.glfwGetTime() * 1.0E9);
            for (String $$3 : $$02) {
                LOGGER.error("GLFW error collected during initialization: {}", (Object)$$3);
            }
        } else {
            throw new IllegalStateException("Failed to initialize GLFW, errors: " + Joiner.on((String)",").join((Iterable)$$02));
        }
        RenderSystem.setErrorCallback((GLFWErrorCallbackI)$$12);
        return $$4;
    }

    public static void _setGlfwErrorCallback(GLFWErrorCallbackI $$0) {
        GLFWErrorCallback $$1 = GLFW.glfwSetErrorCallback((GLFWErrorCallbackI)$$0);
        if ($$1 != null) {
            $$1.free();
        }
    }

    public static boolean _shouldClose(fam $$0) {
        return GLFW.glfwWindowShouldClose((long)$$0.j());
    }

    public static void _init(int $$0, boolean $$1) {
        try {
            CentralProcessor $$2 = new SystemInfo().getHardware().getProcessor();
            cpuInfo = String.format(Locale.ROOT, "%dx %s", $$2.getLogicalProcessorCount(), $$2.getProcessorIdentifier().getName()).replaceAll("\\s+", " ");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        fab.a($$0, $$1);
    }

    public static String _getCpuInfo() {
        return cpuInfo == null ? "<unknown>" : cpuInfo;
    }

    public static void _renderCrosshair(int $$0, boolean $$1, boolean $$2, boolean $$3) {
        if (!($$1 || $$2 || $$3)) {
            return;
        }
        RenderSystem.assertOnRenderThread();
        GlStateManager._depthMask(false);
        GlStateManager._disableCull();
        RenderSystem.setShader(ges::an);
        fbk $$4 = RenderSystem.renderThreadTesselator();
        fbd $$5 = $$4.a(fbn.c.a, fbg.g);
        RenderSystem.lineWidth(4.0f);
        if ($$1) {
            $$5.a(0.0f, 0.0f, 0.0f).a(-16777216).b(1.0f, 0.0f, 0.0f);
            $$5.a($$0, 0.0f, 0.0f).a(-16777216).b(1.0f, 0.0f, 0.0f);
        }
        if ($$2) {
            $$5.a(0.0f, 0.0f, 0.0f).a(-16777216).b(0.0f, 1.0f, 0.0f);
            $$5.a(0.0f, $$0, 0.0f).a(-16777216).b(0.0f, 1.0f, 0.0f);
        }
        if ($$3) {
            $$5.a(0.0f, 0.0f, 0.0f).a(-16777216).b(0.0f, 0.0f, 1.0f);
            $$5.a(0.0f, 0.0f, $$0).a(-16777216).b(0.0f, 0.0f, 1.0f);
        }
        fbe.a($$5.b());
        RenderSystem.lineWidth(2.0f);
        $$5 = $$4.a(fbn.c.a, fbg.g);
        if ($$1) {
            $$5.a(0.0f, 0.0f, 0.0f).a(-65536).b(1.0f, 0.0f, 0.0f);
            $$5.a($$0, 0.0f, 0.0f).a(-65536).b(1.0f, 0.0f, 0.0f);
        }
        if ($$2) {
            $$5.a(0.0f, 0.0f, 0.0f).a(-16711936).b(0.0f, 1.0f, 0.0f);
            $$5.a(0.0f, $$0, 0.0f).a(-16711936).b(0.0f, 1.0f, 0.0f);
        }
        if ($$3) {
            $$5.a(0.0f, 0.0f, 0.0f).a(-8421377).b(0.0f, 0.0f, 1.0f);
            $$5.a(0.0f, 0.0f, $$0).a(-8421377).b(0.0f, 0.0f, 1.0f);
        }
        fbe.a($$5.b());
        RenderSystem.lineWidth(1.0f);
        GlStateManager._enableCull();
        GlStateManager._depthMask(true);
    }

    public static <T> T make(Supplier<T> $$0) {
        return $$0.get();
    }

    public static <T> T make(T $$0, Consumer<T> $$1) {
        $$1.accept($$0);
        return $$0;
    }
}

