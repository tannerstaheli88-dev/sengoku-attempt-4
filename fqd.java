/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.joml.Vector3f
 */
import javax.annotation.Nullable;
import org.joml.Vector3f;

public class fqd
extends fov {
    public static final float b = 62.500004f;
    public static final float c = 0.9765628f;
    private static final Vector3f r = new Vector3f(0.9765628f, 0.9765628f, 0.9765628f);
    @Nullable
    private ghn.a s;

    public fqd(drs $$0, boolean $$1, boolean $$2) {
        super($$0, $$1, $$2);
    }

    @Override
    protected void aT_() {
        super.aT_();
        this.s = ghn.a(this.l.aP(), this.a);
    }

    @Override
    protected void b(fhz $$0, dtc $$1) {
        super.b($$0, $$1);
        boolean $$2 = $$1.b() instanceof dnu;
        if (!$$2) {
            $$0.c().a(0.0f, 35.0f, 0.0f);
        }
    }

    @Override
    protected void a(fhz $$0, dtc $$1) {
        if (this.s == null) {
            return;
        }
        boolean $$2 = $$1.b() instanceof dnu;
        $$0.c().a(0.0f, 31.0f, 0.0f);
        $$0.c().b(62.500004f, 62.500004f, -62.500004f);
        gsq $$3 = gfo.a(this.a);
        fbm $$4 = $$3.a($$0.d(), this.s::a);
        this.s.b.k = $$2;
        this.s.a.a($$0.c(), $$4, 0xF000F0, gqc.d);
    }

    @Override
    protected Vector3f m() {
        return r;
    }
}

