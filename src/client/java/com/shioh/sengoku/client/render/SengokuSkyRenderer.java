package com.shioh.sengoku.client.render;

import com.mojang.blaze3d.platform.GlStateManager.DestFactor;
import com.mojang.blaze3d.platform.GlStateManager.SourceFactor;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import com.shioh.sengoku.client.MusicController;
import net.minecraft.Util;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

public final class SengokuSkyRenderer {

    private enum Blend { ALPHA, ADD, MULTIPLY, SCREEN }

    private enum Weather { ANY, CLEAR, RAIN, THUNDER }

    // Fade times are in day ticks. fadeInStart = -1 means always on.
    private record Layer(ResourceLocation texture, Blend blend, Weather weather, float speed,
                         int fadeInStart, int fadeInEnd, int fadeOutStart, int fadeOutEnd) {}

    private static Layer layer(String path, Blend blend, Weather weather, float speed,
                               int inStart, int inEnd, int outStart, int outEnd) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath("sengoku", "textures/environment/sky/" + path + ".png");
        return new Layer(id, blend, weather, speed, inStart, inEnd, outStart, outEnd);
    }

    private static Layer always(String path, Blend blend, Weather weather, float speed) {
        return layer(path, blend, weather, speed, -1, 0, 0, 0);
    }

    private static final Layer[] OVERWORLD = {
            layer("world0/cloudbox1_1", Blend.MULTIPLY, Weather.CLEAR, 1, 18500, 19500, 11000, 12500),
            layer("world0/cloudbox2", Blend.ADD, Weather.CLEAR, 1, 12500, 13000, 14000, 18000),
            layer("world0/cloudbox4", Blend.MULTIPLY, Weather.CLEAR, 1, 11000, 12500, 12500, 13000),
            layer("world0/cloudbox3", Blend.ADD, Weather.CLEAR, 1, 14000, 18000, 500, 1500),
            layer("world0/cloudbox_rain_01", Blend.ALPHA, Weather.RAIN, 1, 23000, 1000, 11000, 12500),
            layer("world0/cloudbox_rain_02", Blend.ALPHA, Weather.RAIN, 1, 11000, 12500, 23000, 1000),
            layer("world0/cloudbox_rain_03", Blend.ALPHA, Weather.THUNDER, 1, 23000, 1000, 11000, 12500),
            layer("world0/cloudbox_rain_04", Blend.ALPHA, Weather.THUNDER, 1, 11000, 12500, 23000, 1000),
            always("world0/thunder_layer", Blend.MULTIPLY, Weather.THUNDER, 1),
            layer("world0/stars", Blend.ADD, Weather.CLEAR, 0, 12500, 13000, 500, 1500),
            always("world0/stars2", Blend.ADD, Weather.CLEAR, 0)
    };

    private static final Layer[] END = {
            always("world1/skybox_e", Blend.SCREEN, Weather.ANY, 0),
            always("world1/end_sky", Blend.MULTIPLY, Weather.ANY, 0),
            always("world1/skybox_b", Blend.MULTIPLY, Weather.ANY, 0),
            always("world1/cloudbox1_1", Blend.SCREEN, Weather.ANY, 2),
            always("world1/skybox_c", Blend.SCREEN, Weather.ANY, 0)
    };

    private SengokuSkyRenderer() {}

    // 0 = invisible, 1 = completely solid
    private static final float MIST_OPACITY = 0.6F;

    private static final Layer MIST_DAY =
            always("world0/mist_sky", Blend.ALPHA, Weather.ANY, 1);

    // Night fades in from 12000 to 13500 and out from 22500 to 24000
    private static final Layer MIST_NIGHT =
            layer("world0/mist_sky_night", Blend.ALPHA, Weather.ANY, 1, 12000, 13500, 22500, 24000);

    public static void renderMist(Matrix4f viewMatrix, ClientLevel level, float partialTick) {
        float night = fade(MIST_NIGHT, (int) (level.getDayTime() % 24000L));
        float nightAlpha = MIST_OPACITY * night;
        // Keeps the overall opacity steady during the crossfade
        float dayAlpha = night >= 1.0F ? 0.0F : MIST_OPACITY * (1.0F - night) / (1.0F - nightAlpha);

        RenderSystem.enableBlend();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);

        PoseStack poseStack = new PoseStack();
        poseStack.mulPose(viewMatrix);
        poseStack.mulPose(Axis.YP.rotationDegrees(level.getTimeOfDay(partialTick) * 360.0F));

        if (dayAlpha > 0.001F) {
            applyBlend(MIST_DAY.blend(), dayAlpha);
            RenderSystem.setShaderTexture(0, MIST_DAY.texture());
            drawCube(poseStack);
        }
        if (nightAlpha > 0.001F) {
            applyBlend(MIST_NIGHT.blend(), nightAlpha);
            RenderSystem.setShaderTexture(0, MIST_NIGHT.texture());
            drawCube(poseStack);
        }

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
        RenderSystem.depthMask(true);
    }

    // Drawn in order. The first one covers the normal sky.
    private static final Layer[] TATARIGAMI = {
            always("tatarigami/base", Blend.ALPHA, Weather.ANY, 1),
            always("tatarigami/clouds", Blend.ALPHA, Weather.ANY, 8),
            always("tatarigami/glow", Blend.ADD, Weather.ANY, -4)
    };

    private static final float BOSS_FADE_MILLIS = 3000.0F;
    private static float bossStrength = 0.0F;
    private static long lastBossUpdate = 0L;

    public static float bossStrength() {
        return bossStrength;
    }

    private static void updateBossStrength() {
        long now = Util.getMillis();
        float step = (now - lastBossUpdate) / BOSS_FADE_MILLIS;
        lastBossUpdate = now;
        float target = MusicController.isTatarigamiActive() ? 1.0F : 0.0F;
        bossStrength = Mth.approach(bossStrength, target, step);
    }

    public static void renderOverworld(Matrix4f viewMatrix, ClientLevel level, float partialTick) {
        updateBossStrength();
        if (bossStrength < 1.0F) {
            render(OVERWORLD, viewMatrix, level, partialTick, 0.0F, 1.0F);
        }
        if (bossStrength > 0.0F) {
            render(TATARIGAMI, viewMatrix, level, partialTick, 0.0F, bossStrength);
        }
    }

    public static void renderEnd(Matrix4f viewMatrix, ClientLevel level, float partialTick) {
        render(END, viewMatrix, level, partialTick, 90.0F, 1.0F);
    }

    private static void render(Layer[] layers, Matrix4f viewMatrix, ClientLevel level,
                               float partialTick, float yawOffset, float opacity) {
        int time = (int) (level.getDayTime() % 24000L);
        float rain = level.getRainLevel(partialTick);
        float thunder = level.getThunderLevel(partialTick);

        RenderSystem.enableBlend();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);

        for (Layer layer : layers) {
            float weather = switch (layer.weather()) {
                case ANY -> 1.0F;
                case CLEAR -> 1.0F - rain;
                case RAIN -> rain - thunder;
                case THUNDER -> thunder;
            };
            float alpha = Mth.clamp(weather * fade(layer, time) * opacity, 0.0F, 1.0F);
            if (alpha <= 0.001F) continue;

            applyBlend(layer.blend(), alpha);
            RenderSystem.setShaderTexture(0, layer.texture());

            PoseStack poseStack = new PoseStack();
            poseStack.mulPose(viewMatrix);
            float spin = layers == TATARIGAMI
                    ? stormAngle(level, partialTick) * layer.speed()
                    : level.getTimeOfDay(partialTick) * 360.0F * layer.speed();
            poseStack.mulPose(Axis.YP.rotationDegrees(spin + yawOffset));
            drawCube(poseStack);
        }

        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.defaultBlendFunc();
    }

    // Seconds for a speed-1 boss layer to make one full turn. Lower = faster storm.
    private static final int STORM_TURN_SECONDS = 240;

    private static float stormAngle(ClientLevel level, float partialTick) {
        int turnTicks = STORM_TURN_SECONDS * 20;
        return ((level.getGameTime() % turnTicks) + partialTick) * 360.0F / turnTicks;
    }

    private static float fade(Layer layer, int time) {
        if (layer.fadeInStart() < 0) return 1.0F;

        int inLength = Math.floorMod(layer.fadeInEnd() - layer.fadeInStart(), 24000);
        int sinceIn = Math.floorMod(time - layer.fadeInStart(), 24000);
        if (sinceIn < inLength) return sinceIn / (float) inLength;

        int holdLength = Math.floorMod(layer.fadeOutStart() - layer.fadeInEnd(), 24000);
        if (Math.floorMod(time - layer.fadeInEnd(), 24000) < holdLength) return 1.0F;

        int outLength = Math.floorMod(layer.fadeOutEnd() - layer.fadeOutStart(), 24000);
        int sinceOut = Math.floorMod(time - layer.fadeOutStart(), 24000);
        if (sinceOut < outLength) return 1.0F - sinceOut / (float) outLength;

        return 0.0F;
    }

    private static void applyBlend(Blend blend, float a) {
        switch (blend) {
            case ALPHA -> {
                RenderSystem.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, a);
            }
            case ADD -> {
                RenderSystem.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE);
                RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, a);
            }
            case MULTIPLY -> {
                RenderSystem.blendFunc(SourceFactor.DST_COLOR, DestFactor.ONE_MINUS_SRC_ALPHA);
                RenderSystem.setShaderColor(a, a, a, a);
            }
            case SCREEN -> {
                RenderSystem.blendFunc(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_COLOR);
                RenderSystem.setShaderColor(a, a, a, 1.0F);
            }
        }
    }

    private static void drawCube(PoseStack poseStack) {
        BufferBuilder buffer = Tesselator.getInstance()
                .begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);

        // bottom, north, south, top, east, west
        int[] columns = {0, 1, 2, 1, 2, 0};
        int[] rows = {0, 1, 0, 0, 1, 1};

        for (int face = 0; face < 6; face++) {
            poseStack.pushPose();
            if (face == 1) {
                poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
            } else if (face == 2) {
                poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
                poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
            } else if (face == 3) {
                poseStack.mulPose(Axis.XP.rotationDegrees(180.0F));
            } else if (face == 4) {
                poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
                poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F));
            } else if (face == 5) {
                poseStack.mulPose(Axis.ZP.rotationDegrees(-90.0F));
                poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
            }

            Matrix4f matrix = poseStack.last().pose();
            float u0 = columns[face] / 3.0F;
            float u1 = (columns[face] + 1) / 3.0F;
            float v0 = rows[face] / 2.0F;
            float v1 = (rows[face] + 1) / 2.0F;

            buffer.addVertex(matrix, -100.0F, -100.0F, -100.0F).setUv(u0, v0);
            buffer.addVertex(matrix, -100.0F, -100.0F, 100.0F).setUv(u0, v1);
            buffer.addVertex(matrix, 100.0F, -100.0F, 100.0F).setUv(u1, v1);
            buffer.addVertex(matrix, 100.0F, -100.0F, -100.0F).setUv(u1, v0);
            poseStack.popPose();
        }

        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }
}