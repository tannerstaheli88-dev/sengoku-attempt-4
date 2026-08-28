package com.shioh.sengoku.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.shioh.sengoku.client.MistFogState;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;

public class MistWallRenderer {

    private static final int LAT_SEGMENTS = 16;
    private static final int LON_SEGMENTS = 32;
    private static final int SHELLS = 5;
    private static final float FEATHER_THICKNESS = 24.0F;

    public static void register() {
        WorldRenderEvents.AFTER_TRANSLUCENT.register(MistWallRenderer::render);
    }

    private static void render(WorldRenderContext context) {
        float strength = MistFogState.mistStrength;
        if (strength <= 0.001F) return;

        Camera camera = context.camera();
        var camPos = camera.getPosition();

        int renderDistanceChunks = Minecraft.getInstance().options.getEffectiveRenderDistance();
        float outerRadius = (renderDistanceChunks * 16) - 8.0F;

        long dayTime = context.world().getDayTime() % 24000L;
        float angle = ((float) (dayTime - 6000L) / 24000F) * Mth.TWO_PI;
        float brightness = (Mth.cos(angle) + 1.0F) / 2.0F;
        float r = Mth.lerp(brightness, 0.25F, 0.85F);
        float g = Mth.lerp(brightness, 0.28F, 0.87F);
        float b = Mth.lerp(brightness, 0.35F, 0.87F);

        Matrix4f matrix = context.positionMatrix();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(GameRenderer::getPositionColorShader);

        Tesselator tesselator = Tesselator.getInstance();

        for (int shell = 0; shell < SHELLS; shell++) {
            float t = (shell + 1) / (float) SHELLS;
            float shellRadius = outerRadius - FEATHER_THICKNESS + (FEATHER_THICKNESS * t);
            float shellAlpha = strength * 0.35F * (t * t + 0.15F);

            for (int lat = 0; lat < LAT_SEGMENTS; lat++) {
                double theta1 = Math.PI * lat / LAT_SEGMENTS;
                double theta2 = Math.PI * (lat + 1) / LAT_SEGMENTS;

                BufferBuilder buffer = tesselator.begin(VertexFormat.Mode.TRIANGLE_STRIP, DefaultVertexFormat.POSITION_COLOR);

                for (int lon = 0; lon <= LON_SEGMENTS; lon++) {
                    double phi = 2.0 * Math.PI * lon / LON_SEGMENTS;

                    float x1 = (float) (Math.sin(theta1) * Math.cos(phi) * shellRadius);
                    float y1 = (float) (Math.cos(theta1) * shellRadius);
                    float z1 = (float) (Math.sin(theta1) * Math.sin(phi) * shellRadius);

                    float x2 = (float) (Math.sin(theta2) * Math.cos(phi) * shellRadius);
                    float y2 = (float) (Math.cos(theta2) * shellRadius);
                    float z2 = (float) (Math.sin(theta2) * Math.sin(phi) * shellRadius);

                    buffer.addVertex(matrix, x1, y1, z1).setColor(r, g, b, shellAlpha);
                    buffer.addVertex(matrix, x2, y2, z2).setColor(r, g, b, shellAlpha);
                }

                BufferUploader.drawWithShader(buffer.buildOrThrow());
            }
        }

        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
}