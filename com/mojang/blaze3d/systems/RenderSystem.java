/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Queues
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.ints.IntConsumer
 *  javax.annotation.Nullable
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 *  org.lwjgl.glfw.GLFW
 *  org.lwjgl.glfw.GLFWErrorCallbackI
 *  org.slf4j.Logger
 */
package com.mojang.blaze3d.systems;

import com.google.common.collect.Queues;
import com.mojang.blaze3d.platform.GLX;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.IntConsumer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallbackI;
import org.slf4j.Logger;

@ezb
public class RenderSystem {
    static final Logger LOGGER = LogUtils.getLogger();
    private static final ConcurrentLinkedQueue<ezt> recordingQueue = Queues.newConcurrentLinkedQueue();
    private static final fbk RENDER_THREAD_TESSELATOR = new fbk(1536);
    private static final int MINIMUM_ATLAS_TEXTURE_SIZE = 1024;
    @Nullable
    private static Thread renderThread;
    private static int MAX_SUPPORTED_TEXTURE_SIZE;
    private static boolean isInInit;
    private static double lastDrawTime;
    private static final a sharedSequential;
    private static final a sharedSequentialQuad;
    private static final a sharedSequentialLines;
    private static Matrix4f projectionMatrix;
    private static Matrix4f savedProjectionMatrix;
    private static fbq vertexSorting;
    private static fbq savedVertexSorting;
    private static final Matrix4fStack modelViewStack;
    private static Matrix4f modelViewMatrix;
    private static Matrix4f textureMatrix;
    private static final int[] shaderTextures;
    private static final float[] shaderColor;
    private static float shaderGlintAlpha;
    private static float shaderFogStart;
    private static float shaderFogEnd;
    private static final float[] shaderFogColor;
    private static fav shaderFogShape;
    private static final Vector3f[] shaderLightDirections;
    private static float shaderGameTime;
    private static float shaderLineWidth;
    private static String apiDescription;
    @Nullable
    private static gfn shader;
    private static final AtomicLong pollEventsWaitStart;
    private static final AtomicBoolean pollingEvents;

    public static void initRenderThread() {
        if (renderThread != null) {
            throw new IllegalStateException("Could not initialize render thread");
        }
        renderThread = Thread.currentThread();
    }

    public static boolean isOnRenderThread() {
        return Thread.currentThread() == renderThread;
    }

    public static boolean isOnRenderThreadOrInit() {
        return isInInit || RenderSystem.isOnRenderThread();
    }

    public static void assertOnRenderThreadOrInit() {
        if (isInInit || RenderSystem.isOnRenderThread()) {
            return;
        }
        throw RenderSystem.constructThreadException();
    }

    public static void assertOnRenderThread() {
        if (!RenderSystem.isOnRenderThread()) {
            throw RenderSystem.constructThreadException();
        }
    }

    private static IllegalStateException constructThreadException() {
        return new IllegalStateException("Rendersystem called from wrong thread");
    }

    public static void recordRenderCall(ezt $$0) {
        recordingQueue.add($$0);
    }

    private static void pollEvents() {
        pollEventsWaitStart.set(ad.c());
        pollingEvents.set(true);
        GLFW.glfwPollEvents();
        pollingEvents.set(false);
    }

    public static boolean isFrozenAtPollEvents() {
        return pollingEvents.get() && ad.c() - pollEventsWaitStart.get() > 200L;
    }

    public static void flipFrame(long $$0) {
        RenderSystem.pollEvents();
        RenderSystem.replayQueue();
        fbk.b().c();
        GLFW.glfwSwapBuffers((long)$$0);
        RenderSystem.pollEvents();
    }

    public static void replayQueue() {
        while (!recordingQueue.isEmpty()) {
            ezt $$0 = recordingQueue.poll();
            $$0.execute();
        }
    }

    public static void limitDisplayFPS(int $$0) {
        double $$1 = lastDrawTime + 1.0 / (double)$$0;
        double $$2 = GLFW.glfwGetTime();
        while ($$2 < $$1) {
            GLFW.glfwWaitEventsTimeout((double)($$1 - $$2));
            $$2 = GLFW.glfwGetTime();
        }
        lastDrawTime = $$2;
    }

    public static void disableDepthTest() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._disableDepthTest();
    }

    public static void enableDepthTest() {
        GlStateManager._enableDepthTest();
    }

    public static void enableScissor(int $$0, int $$1, int $$2, int $$3) {
        GlStateManager._enableScissorTest();
        GlStateManager._scissorBox($$0, $$1, $$2, $$3);
    }

    public static void disableScissor() {
        GlStateManager._disableScissorTest();
    }

    public static void depthFunc(int $$0) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._depthFunc($$0);
    }

    public static void depthMask(boolean $$0) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._depthMask($$0);
    }

    public static void enableBlend() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._enableBlend();
    }

    public static void disableBlend() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._disableBlend();
    }

    public static void blendFunc(GlStateManager.SourceFactor $$0, GlStateManager.DestFactor $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._blendFunc($$0.value, $$1.value);
    }

    public static void blendFunc(int $$0, int $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._blendFunc($$0, $$1);
    }

    public static void blendFuncSeparate(GlStateManager.SourceFactor $$0, GlStateManager.DestFactor $$1, GlStateManager.SourceFactor $$2, GlStateManager.DestFactor $$3) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._blendFuncSeparate($$0.value, $$1.value, $$2.value, $$3.value);
    }

    public static void blendFuncSeparate(int $$0, int $$1, int $$2, int $$3) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._blendFuncSeparate($$0, $$1, $$2, $$3);
    }

    public static void blendEquation(int $$0) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._blendEquation($$0);
    }

    public static void enableCull() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._enableCull();
    }

    public static void disableCull() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._disableCull();
    }

    public static void polygonMode(int $$0, int $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._polygonMode($$0, $$1);
    }

    public static void enablePolygonOffset() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._enablePolygonOffset();
    }

    public static void disablePolygonOffset() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._disablePolygonOffset();
    }

    public static void polygonOffset(float $$0, float $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._polygonOffset($$0, $$1);
    }

    public static void enableColorLogicOp() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._enableColorLogicOp();
    }

    public static void disableColorLogicOp() {
        RenderSystem.assertOnRenderThread();
        GlStateManager._disableColorLogicOp();
    }

    public static void logicOp(GlStateManager.g $$0) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._logicOp($$0.q);
    }

    public static void activeTexture(int $$0) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._activeTexture($$0);
    }

    public static void texParameter(int $$0, int $$1, int $$2) {
        GlStateManager._texParameter($$0, $$1, $$2);
    }

    public static void deleteTexture(int $$0) {
        GlStateManager._deleteTexture($$0);
    }

    public static void bindTextureForSetup(int $$0) {
        RenderSystem.bindTexture($$0);
    }

    public static void bindTexture(int $$0) {
        GlStateManager._bindTexture($$0);
    }

    public static void viewport(int $$0, int $$1, int $$2, int $$3) {
        GlStateManager._viewport($$0, $$1, $$2, $$3);
    }

    public static void colorMask(boolean $$0, boolean $$1, boolean $$2, boolean $$3) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._colorMask($$0, $$1, $$2, $$3);
    }

    public static void stencilFunc(int $$0, int $$1, int $$2) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._stencilFunc($$0, $$1, $$2);
    }

    public static void stencilMask(int $$0) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._stencilMask($$0);
    }

    public static void stencilOp(int $$0, int $$1, int $$2) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._stencilOp($$0, $$1, $$2);
    }

    public static void clearDepth(double $$0) {
        GlStateManager._clearDepth($$0);
    }

    public static void clearColor(float $$0, float $$1, float $$2, float $$3) {
        GlStateManager._clearColor($$0, $$1, $$2, $$3);
    }

    public static void clearStencil(int $$0) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._clearStencil($$0);
    }

    public static void clear(int $$0, boolean $$1) {
        GlStateManager._clear($$0, $$1);
    }

    public static void setShaderFogStart(float $$0) {
        RenderSystem.assertOnRenderThread();
        shaderFogStart = $$0;
    }

    public static float getShaderFogStart() {
        RenderSystem.assertOnRenderThread();
        return shaderFogStart;
    }

    public static void setShaderGlintAlpha(double $$0) {
        RenderSystem.setShaderGlintAlpha((float)$$0);
    }

    public static void setShaderGlintAlpha(float $$0) {
        RenderSystem.assertOnRenderThread();
        shaderGlintAlpha = $$0;
    }

    public static float getShaderGlintAlpha() {
        RenderSystem.assertOnRenderThread();
        return shaderGlintAlpha;
    }

    public static void setShaderFogEnd(float $$0) {
        RenderSystem.assertOnRenderThread();
        shaderFogEnd = $$0;
    }

    public static float getShaderFogEnd() {
        RenderSystem.assertOnRenderThread();
        return shaderFogEnd;
    }

    public static void setShaderFogColor(float $$0, float $$1, float $$2, float $$3) {
        RenderSystem.assertOnRenderThread();
        RenderSystem.shaderFogColor[0] = $$0;
        RenderSystem.shaderFogColor[1] = $$1;
        RenderSystem.shaderFogColor[2] = $$2;
        RenderSystem.shaderFogColor[3] = $$3;
    }

    public static void setShaderFogColor(float $$0, float $$1, float $$2) {
        RenderSystem.setShaderFogColor($$0, $$1, $$2, 1.0f);
    }

    public static float[] getShaderFogColor() {
        RenderSystem.assertOnRenderThread();
        return shaderFogColor;
    }

    public static void setShaderFogShape(fav $$0) {
        RenderSystem.assertOnRenderThread();
        shaderFogShape = $$0;
    }

    public static fav getShaderFogShape() {
        RenderSystem.assertOnRenderThread();
        return shaderFogShape;
    }

    public static void setShaderLights(Vector3f $$0, Vector3f $$1) {
        RenderSystem.assertOnRenderThread();
        RenderSystem.shaderLightDirections[0] = $$0;
        RenderSystem.shaderLightDirections[1] = $$1;
    }

    public static void setupShaderLights(gfn $$0) {
        RenderSystem.assertOnRenderThread();
        if ($$0.g != null) {
            $$0.g.a(shaderLightDirections[0]);
        }
        if ($$0.h != null) {
            $$0.h.a(shaderLightDirections[1]);
        }
    }

    public static void setShaderColor(float $$0, float $$1, float $$2, float $$3) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> RenderSystem._setShaderColor($$0, $$1, $$2, $$3));
        } else {
            RenderSystem._setShaderColor($$0, $$1, $$2, $$3);
        }
    }

    private static void _setShaderColor(float $$0, float $$1, float $$2, float $$3) {
        RenderSystem.shaderColor[0] = $$0;
        RenderSystem.shaderColor[1] = $$1;
        RenderSystem.shaderColor[2] = $$2;
        RenderSystem.shaderColor[3] = $$3;
    }

    public static float[] getShaderColor() {
        RenderSystem.assertOnRenderThread();
        return shaderColor;
    }

    public static void drawElements(int $$0, int $$1, int $$2) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._drawElements($$0, $$1, $$2, 0L);
    }

    public static void lineWidth(float $$0) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> {
                shaderLineWidth = $$0;
            });
        } else {
            shaderLineWidth = $$0;
        }
    }

    public static float getShaderLineWidth() {
        RenderSystem.assertOnRenderThread();
        return shaderLineWidth;
    }

    public static void pixelStore(int $$0, int $$1) {
        GlStateManager._pixelStore($$0, $$1);
    }

    public static void readPixels(int $$0, int $$1, int $$2, int $$3, int $$4, int $$5, ByteBuffer $$6) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._readPixels($$0, $$1, $$2, $$3, $$4, $$5, $$6);
    }

    public static void getString(int $$0, Consumer<String> $$1) {
        RenderSystem.assertOnRenderThread();
        $$1.accept(GlStateManager._getString($$0));
    }

    public static String getBackendDescription() {
        return String.format(Locale.ROOT, "LWJGL version %s", GLX._getLWJGLVersion());
    }

    public static String getApiDescription() {
        return apiDescription;
    }

    public static azo.a initBackendSystem() {
        return GLX._initGlfw()::getAsLong;
    }

    public static void initRenderer(int $$0, boolean $$1) {
        GLX._init($$0, $$1);
        apiDescription = GLX.getOpenGLVersionString();
    }

    public static void setErrorCallback(GLFWErrorCallbackI $$0) {
        GLX._setGlfwErrorCallback($$0);
    }

    public static void renderCrosshair(int $$0) {
        RenderSystem.assertOnRenderThread();
        GLX._renderCrosshair($$0, true, true, true);
    }

    public static String getCapsString() {
        RenderSystem.assertOnRenderThread();
        return "Using framebuffer using OpenGL 3.2";
    }

    public static void setupDefaultState(int $$0, int $$1, int $$2, int $$3) {
        GlStateManager._clearDepth(1.0);
        GlStateManager._enableDepthTest();
        GlStateManager._depthFunc(515);
        projectionMatrix.identity();
        savedProjectionMatrix.identity();
        modelViewMatrix.identity();
        textureMatrix.identity();
        GlStateManager._viewport($$0, $$1, $$2, $$3);
    }

    public static int maxSupportedTextureSize() {
        if (MAX_SUPPORTED_TEXTURE_SIZE == -1) {
            RenderSystem.assertOnRenderThreadOrInit();
            int $$0 = GlStateManager._getInteger(3379);
            for (int $$1 = Math.max(32768, $$0); $$1 >= 1024; $$1 >>= 1) {
                GlStateManager._texImage2D(32868, 0, 6408, $$1, $$1, 0, 6408, 5121, null);
                int $$2 = GlStateManager._getTexLevelParameter(32868, 0, 4096);
                if ($$2 == 0) continue;
                MAX_SUPPORTED_TEXTURE_SIZE = $$1;
                return $$1;
            }
            MAX_SUPPORTED_TEXTURE_SIZE = Math.max($$0, 1024);
            LOGGER.info("Failed to determine maximum texture size by probing, trying GL_MAX_TEXTURE_SIZE = {}", (Object)MAX_SUPPORTED_TEXTURE_SIZE);
        }
        return MAX_SUPPORTED_TEXTURE_SIZE;
    }

    public static void glBindBuffer(int $$0, int $$1) {
        GlStateManager._glBindBuffer($$0, $$1);
    }

    public static void glBindVertexArray(int $$0) {
        GlStateManager._glBindVertexArray($$0);
    }

    public static void glBufferData(int $$0, ByteBuffer $$1, int $$2) {
        RenderSystem.assertOnRenderThreadOrInit();
        GlStateManager._glBufferData($$0, $$1, $$2);
    }

    public static void glDeleteBuffers(int $$0) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glDeleteBuffers($$0);
    }

    public static void glDeleteVertexArrays(int $$0) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glDeleteVertexArrays($$0);
    }

    public static void glUniform1i(int $$0, int $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniform1i($$0, $$1);
    }

    public static void glUniform1(int $$0, IntBuffer $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniform1($$0, $$1);
    }

    public static void glUniform2(int $$0, IntBuffer $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniform2($$0, $$1);
    }

    public static void glUniform3(int $$0, IntBuffer $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniform3($$0, $$1);
    }

    public static void glUniform4(int $$0, IntBuffer $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniform4($$0, $$1);
    }

    public static void glUniform1(int $$0, FloatBuffer $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniform1($$0, $$1);
    }

    public static void glUniform2(int $$0, FloatBuffer $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniform2($$0, $$1);
    }

    public static void glUniform3(int $$0, FloatBuffer $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniform3($$0, $$1);
    }

    public static void glUniform4(int $$0, FloatBuffer $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniform4($$0, $$1);
    }

    public static void glUniformMatrix2(int $$0, boolean $$1, FloatBuffer $$2) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniformMatrix2($$0, $$1, $$2);
    }

    public static void glUniformMatrix3(int $$0, boolean $$1, FloatBuffer $$2) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniformMatrix3($$0, $$1, $$2);
    }

    public static void glUniformMatrix4(int $$0, boolean $$1, FloatBuffer $$2) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._glUniformMatrix4($$0, $$1, $$2);
    }

    public static void setupOverlayColor(int $$0, int $$1) {
        RenderSystem.assertOnRenderThread();
        RenderSystem.setShaderTexture(1, $$0);
    }

    public static void teardownOverlayColor() {
        RenderSystem.assertOnRenderThread();
        RenderSystem.setShaderTexture(1, 0);
    }

    public static void setupLevelDiffuseLighting(Vector3f $$0, Vector3f $$1) {
        RenderSystem.assertOnRenderThread();
        RenderSystem.setShaderLights($$0, $$1);
    }

    public static void setupGuiFlatDiffuseLighting(Vector3f $$0, Vector3f $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager.setupGuiFlatDiffuseLighting($$0, $$1);
    }

    public static void setupGui3DDiffuseLighting(Vector3f $$0, Vector3f $$1) {
        RenderSystem.assertOnRenderThread();
        GlStateManager.setupGui3DDiffuseLighting($$0, $$1);
    }

    public static void beginInitialization() {
        isInInit = true;
    }

    public static void finishInitialization() {
        isInInit = false;
        if (!recordingQueue.isEmpty()) {
            RenderSystem.replayQueue();
        }
        if (!recordingQueue.isEmpty()) {
            throw new IllegalStateException("Recorded to render queue during initialization");
        }
    }

    public static void glGenBuffers(Consumer<Integer> $$0) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> $$0.accept(GlStateManager._glGenBuffers()));
        } else {
            $$0.accept(GlStateManager._glGenBuffers());
        }
    }

    public static void glGenVertexArrays(Consumer<Integer> $$0) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> $$0.accept(GlStateManager._glGenVertexArrays()));
        } else {
            $$0.accept(GlStateManager._glGenVertexArrays());
        }
    }

    public static fbk renderThreadTesselator() {
        RenderSystem.assertOnRenderThread();
        return RENDER_THREAD_TESSELATOR;
    }

    public static void defaultBlendFunc() {
        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
    }

    @Deprecated
    public static void runAsFancy(Runnable $$0) {
        boolean $$1 = fgo.O();
        if (!$$1) {
            $$0.run();
            return;
        }
        fgr<fgh> $$2 = fgo.Q().m.j();
        fgh $$3 = $$2.c();
        $$2.a(fgh.b);
        $$0.run();
        $$2.a($$3);
    }

    public static void setShader(Supplier<gfn> $$0) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> {
                shader = (gfn)$$0.get();
            });
        } else {
            shader = $$0.get();
        }
    }

    @Nullable
    public static gfn getShader() {
        RenderSystem.assertOnRenderThread();
        return shader;
    }

    public static void setShaderTexture(int $$0, akr $$1) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> RenderSystem._setShaderTexture($$0, $$1));
        } else {
            RenderSystem._setShaderTexture($$0, $$1);
        }
    }

    public static void _setShaderTexture(int $$0, akr $$1) {
        if ($$0 >= 0 && $$0 < shaderTextures.length) {
            gqm $$2 = fgo.Q().aa();
            gpw $$3 = $$2.b($$1);
            RenderSystem.shaderTextures[$$0] = $$3.a();
        }
    }

    public static void setShaderTexture(int $$0, int $$1) {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> RenderSystem._setShaderTexture($$0, $$1));
        } else {
            RenderSystem._setShaderTexture($$0, $$1);
        }
    }

    public static void _setShaderTexture(int $$0, int $$1) {
        if ($$0 >= 0 && $$0 < shaderTextures.length) {
            RenderSystem.shaderTextures[$$0] = $$1;
        }
    }

    public static int getShaderTexture(int $$0) {
        RenderSystem.assertOnRenderThread();
        if ($$0 >= 0 && $$0 < shaderTextures.length) {
            return shaderTextures[$$0];
        }
        return 0;
    }

    public static void setProjectionMatrix(Matrix4f $$0, fbq $$1) {
        Matrix4f $$2 = new Matrix4f((Matrix4fc)$$0);
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> {
                projectionMatrix = $$2;
                vertexSorting = $$1;
            });
        } else {
            projectionMatrix = $$2;
            vertexSorting = $$1;
        }
    }

    public static void setTextureMatrix(Matrix4f $$0) {
        Matrix4f $$1 = new Matrix4f((Matrix4fc)$$0);
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> {
                textureMatrix = $$1;
            });
        } else {
            textureMatrix = $$1;
        }
    }

    public static void resetTextureMatrix() {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> textureMatrix.identity());
        } else {
            textureMatrix.identity();
        }
    }

    public static void applyModelViewMatrix() {
        Matrix4f $$0 = new Matrix4f((Matrix4fc)modelViewStack);
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> {
                modelViewMatrix = $$0;
            });
        } else {
            modelViewMatrix = $$0;
        }
    }

    public static void backupProjectionMatrix() {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> RenderSystem._backupProjectionMatrix());
        } else {
            RenderSystem._backupProjectionMatrix();
        }
    }

    private static void _backupProjectionMatrix() {
        savedProjectionMatrix = projectionMatrix;
        savedVertexSorting = vertexSorting;
    }

    public static void restoreProjectionMatrix() {
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> RenderSystem._restoreProjectionMatrix());
        } else {
            RenderSystem._restoreProjectionMatrix();
        }
    }

    private static void _restoreProjectionMatrix() {
        projectionMatrix = savedProjectionMatrix;
        vertexSorting = savedVertexSorting;
    }

    public static Matrix4f getProjectionMatrix() {
        RenderSystem.assertOnRenderThread();
        return projectionMatrix;
    }

    public static Matrix4f getModelViewMatrix() {
        RenderSystem.assertOnRenderThread();
        return modelViewMatrix;
    }

    public static Matrix4fStack getModelViewStack() {
        return modelViewStack;
    }

    public static Matrix4f getTextureMatrix() {
        RenderSystem.assertOnRenderThread();
        return textureMatrix;
    }

    public static a getSequentialBuffer(fbn.c $$0) {
        RenderSystem.assertOnRenderThread();
        return switch ($$0) {
            case fbn.c.h -> sharedSequentialQuad;
            case fbn.c.a -> sharedSequentialLines;
            default -> sharedSequential;
        };
    }

    public static void setShaderGameTime(long $$0, float $$1) {
        float $$2 = ((float)($$0 % 24000L) + $$1) / 24000.0f;
        if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall(() -> {
                shaderGameTime = $$2;
            });
        } else {
            shaderGameTime = $$2;
        }
    }

    public static float getShaderGameTime() {
        RenderSystem.assertOnRenderThread();
        return shaderGameTime;
    }

    public static fbq getVertexSorting() {
        RenderSystem.assertOnRenderThread();
        return vertexSorting;
    }

    static {
        MAX_SUPPORTED_TEXTURE_SIZE = -1;
        lastDrawTime = Double.MIN_VALUE;
        sharedSequential = new a(1, 1, java.util.function.IntConsumer::accept);
        sharedSequentialQuad = new a(4, 6, ($$0, $$1) -> {
            $$0.accept($$1 + 0);
            $$0.accept($$1 + 1);
            $$0.accept($$1 + 2);
            $$0.accept($$1 + 2);
            $$0.accept($$1 + 3);
            $$0.accept($$1 + 0);
        });
        sharedSequentialLines = new a(4, 6, ($$0, $$1) -> {
            $$0.accept($$1 + 0);
            $$0.accept($$1 + 1);
            $$0.accept($$1 + 2);
            $$0.accept($$1 + 3);
            $$0.accept($$1 + 2);
            $$0.accept($$1 + 1);
        });
        projectionMatrix = new Matrix4f();
        savedProjectionMatrix = new Matrix4f();
        vertexSorting = fbq.a;
        savedVertexSorting = fbq.a;
        modelViewStack = new Matrix4fStack(16);
        modelViewMatrix = new Matrix4f();
        textureMatrix = new Matrix4f();
        shaderTextures = new int[12];
        shaderColor = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
        shaderGlintAlpha = 1.0f;
        shaderFogEnd = 1.0f;
        shaderFogColor = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        shaderFogShape = fav.a;
        shaderLightDirections = new Vector3f[2];
        shaderLineWidth = 1.0f;
        apiDescription = "Unknown";
        pollEventsWaitStart = new AtomicLong();
        pollingEvents = new AtomicBoolean(false);
    }

    public static final class com.mojang.blaze3d.systems.RenderSystem$a {
        private final int a;
        private final int b;
        private final a c;
        private int d;
        private fbn.b e = fbn.b.a;
        private int f;

        com.mojang.blaze3d.systems.RenderSystem$a(int $$0, int $$1, a $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public boolean a(int $$0) {
            return $$0 <= this.f;
        }

        public void b(int $$0) {
            if (this.d == 0) {
                this.d = GlStateManager._glGenBuffers();
            }
            GlStateManager._glBindBuffer(34963, this.d);
            this.c($$0);
        }

        private void c(int $$0) {
            if (this.a($$0)) {
                return;
            }
            $$0 = ayo.d($$0 * 2, this.b);
            LOGGER.debug("Growing IndexBuffer: Old limit {}, new limit {}.", (Object)this.f, (Object)$$0);
            int $$1 = $$0 / this.b;
            int $$2 = $$1 * this.a;
            fbn.b $$3 = fbn.b.a($$2);
            int $$4 = ayo.d($$0 * $$3.d, 4);
            GlStateManager._glBufferData(34963, $$4, 35048);
            ByteBuffer $$5 = GlStateManager._glMapBuffer(34963, 35001);
            if ($$5 == null) {
                throw new RuntimeException("Failed to map GL buffer");
            }
            this.e = $$3;
            IntConsumer $$6 = this.a($$5);
            for (int $$7 = 0; $$7 < $$0; $$7 += this.b) {
                this.c.accept($$6, $$7 * this.a / this.b);
            }
            GlStateManager._glUnmapBuffer(34963);
            this.f = $$0;
        }

        private IntConsumer a(ByteBuffer $$0) {
            switch (this.e) {
                case a: {
                    return $$1 -> $$0.putShort((short)$$1);
                }
            }
            return $$0::putInt;
        }

        public fbn.b a() {
            return this.e;
        }

        static interface a {
            public void accept(IntConsumer var1, int var2);
        }
    }
}

