/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
import org.joml.Matrix4f;

public class ghs<T extends drz>
implements ggz<T> {
    public static final akr a = akr.b("textures/environment/end_sky.png");
    public static final akr b = akr.b("textures/entity/end_portal.png");

    public ghs(gha.a $$0) {
    }

    @Override
    public void a(T $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        Matrix4f $$6 = $$2.c().a();
        this.a($$0, $$6, $$3.getBuffer(this.d()));
    }

    private void a(T $$0, Matrix4f $$1, fbm $$2) {
        float $$3 = this.c();
        float $$4 = this.b();
        this.a($$0, $$1, $$2, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, ji.d);
        this.a($$0, $$1, $$2, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ji.c);
        this.a($$0, $$1, $$2, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, ji.f);
        this.a($$0, $$1, $$2, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, ji.e);
        this.a($$0, $$1, $$2, 0.0f, 1.0f, $$3, $$3, 0.0f, 0.0f, 1.0f, 1.0f, ji.a);
        this.a($$0, $$1, $$2, 0.0f, 1.0f, $$4, $$4, 1.0f, 1.0f, 0.0f, 0.0f, ji.b);
    }

    private void a(T $$0, Matrix4f $$1, fbm $$2, float $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9, float $$10, ji $$11) {
        if (((drz)$$0).a($$11)) {
            $$2.a($$1, $$3, $$5, $$7);
            $$2.a($$1, $$4, $$5, $$8);
            $$2.a($$1, $$4, $$6, $$9);
            $$2.a($$1, $$3, $$6, $$10);
        }
    }

    protected float b() {
        return 0.75f;
    }

    protected float c() {
        return 0.375f;
    }

    protected gfh d() {
        return gfh.u();
    }
}

