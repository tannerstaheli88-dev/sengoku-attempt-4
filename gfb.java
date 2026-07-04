/*
 * Decompiled with CFR 0.152.
 */
import com.mojang.blaze3d.systems.RenderSystem;

public class gfb {
    public static final akr a = akr.b("textures/gui/title/background/panorama_overlay.png");
    private final fgo b;
    private final gen c;
    private float d;
    private float e;

    public gfb(gen $$0) {
        this.c = $$0;
        this.b = fgo.Q();
    }

    public void a(fhz $$0, int $$1, int $$2, float $$3, float $$4) {
        float $$5 = (float)((double)$$4 * this.b.m.s().c());
        this.d = gfb.a(this.d + $$5 * 0.1f, 360.0f);
        this.e = gfb.a(this.e + $$5 * 0.001f, (float)Math.PI * 2);
        this.c.a(this.b, 10.0f, -this.d, $$3);
        RenderSystem.enableBlend();
        $$0.a(1.0f, 1.0f, 1.0f, $$3);
        $$0.a(a, 0, 0, $$1, $$2, 0.0f, 0.0f, 16, 128, 16, 128);
        $$0.a(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.disableBlend();
    }

    private static float a(float $$0, float $$1) {
        return $$0 > $$1 ? $$0 - $$1 : $$0;
    }
}

