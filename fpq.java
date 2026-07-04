/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
import org.joml.Vector3f;

public class fpq
extends fov {
    public static final float b = 4.5f;
    private static final Vector3f c = new Vector3f(1.0f, 1.0f, 1.0f);
    private static final int r = 16;
    private static final int s = 16;
    private final akr u;

    public fpq(drs $$0, boolean $$1, boolean $$2) {
        super($$0, $$1, $$2, wz.c("hanging_sign.edit"));
        this.u = akr.b("textures/gui/hanging_signs/" + this.a.b() + ".png");
    }

    @Override
    protected void b(fhz $$0, dtc $$1) {
        $$0.c().a((float)this.m / 2.0f, 125.0f, 50.0f);
    }

    @Override
    protected void a(fhz $$0, dtc $$1) {
        $$0.c().a(0.0f, -13.0f, 0.0f);
        $$0.c().b(4.5f, 4.5f, 1.0f);
        $$0.a(this.u, -8, -8, 0.0f, 0.0f, 16, 16, 16, 16);
    }

    @Override
    protected Vector3f m() {
        return c;
    }
}

