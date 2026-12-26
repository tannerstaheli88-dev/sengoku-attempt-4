package com.shioh.sengoku.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.shioh.sengoku.network.MobPosturePayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

import java.util.HashMap;
import java.util.Map;

public final class MobPostureBarRenderer {
    private static final float HALF_WIDTH = 0.45F;
    private static final float HEIGHT = 0.07F;
    private static final double MAX_DISTANCE = 24.0D;

    private record Bar(int damage, int max, long received) {}
    private static final Map<Integer, Bar> BARS = new HashMap<>();

    private MobPostureBarRenderer() {}

    public static void init() {
        ClientPlayNetworking.registerGlobalReceiver(MobPosturePayload.TYPE, (payload, context) ->
            context.client().execute(() -> {
                if (context.client().level == null) return;
                if (payload.damage() <= 0) BARS.remove(payload.entityId());
                else BARS.put(payload.entityId(), new Bar(payload.damage(), payload.max(),
                        context.client().level.getGameTime()));
            }));
        WorldRenderEvents.AFTER_ENTITIES.register(MobPostureBarRenderer::render);
    }

    private static void render(WorldRenderContext context) {
        Minecraft client = Minecraft.getInstance();
        if (client.level == null || client.options.hideGui || BARS.isEmpty() || context.consumers() == null) return;

        long now = client.level.getGameTime();
        // The server refreshes every 20 ticks, so older entries are dead or gone
        BARS.values().removeIf(bar -> Math.abs(now - bar.received()) > 40L);

        float partial = context.tickCounter().getGameTimeDeltaPartialTick(false);
        Vec3 camera = context.camera().getPosition();
        PoseStack pose = context.matrixStack();
        VertexConsumer buffer = context.consumers().getBuffer(RenderType.debugQuads());

        for (Map.Entry<Integer, Bar> entry : BARS.entrySet()) {
            Entity entity = client.level.getEntity(entry.getKey());
            if (!(entity instanceof LivingEntity living) || !living.isAlive() || living.isInvisible()) continue;

            double x = Mth.lerp(partial, living.xOld, living.getX());
            double y = Mth.lerp(partial, living.yOld, living.getY()) + living.getBbHeight()
                    + (living.hasCustomName() ? 0.65D : 0.35D);
            double z = Mth.lerp(partial, living.zOld, living.getZ());
            if (camera.distanceToSqr(x, y, z) > MAX_DISTANCE * MAX_DISTANCE) continue;

            Bar bar = entry.getValue();
            float ratio = Mth.clamp(bar.damage() / (float) Math.max(1, bar.max()), 0.0F, 1.0F);
            float fill = 0.02F + (HALF_WIDTH - 0.02F) * ratio;
            int color = ratio >= 1.0F ? 0xFFE0524A : 0xFFE9F1F5;

            pose.pushPose();
            pose.translate(x - camera.x, y - camera.y, z - camera.z);
            pose.mulPose(context.camera().rotation());
            Matrix4f matrix = pose.last().pose();
            quad(buffer, matrix, -HALF_WIDTH, 0.0F, HALF_WIDTH, HEIGHT, 0.0F, 0x90000000);
            quad(buffer, matrix, -fill, 0.0F, fill, HEIGHT, 0.002F, color);
            quad(buffer, matrix, -0.008F, -0.015F, 0.008F, HEIGHT + 0.015F, 0.004F, 0xFFF6FBFF);
            pose.popPose();
        }
    }

    private static void quad(VertexConsumer buffer, Matrix4f matrix, float x1, float y1, float x2, float y2,
                             float z, int color) {
        buffer.addVertex(matrix, x1, y1, z).setColor(color);
        buffer.addVertex(matrix, x2, y1, z).setColor(color);
        buffer.addVertex(matrix, x2, y2, z).setColor(color);
        buffer.addVertex(matrix, x1, y2, z).setColor(color);
    }
}