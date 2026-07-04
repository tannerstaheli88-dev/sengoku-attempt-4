/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public abstract class cic
implements cik {
    protected final cia a;

    public cic(cia $$0) {
        this.a = $$0;
    }

    @Override
    public boolean a() {
        return false;
    }

    @Override
    public void b() {
    }

    @Override
    public void c() {
    }

    @Override
    public void a(chz $$0, jd $$1, brk $$2, @Nullable cmx $$3) {
    }

    @Override
    public void d() {
    }

    @Override
    public void e() {
    }

    @Override
    public float f() {
        return 0.6f;
    }

    @Override
    @Nullable
    public exc g() {
        return null;
    }

    @Override
    public float a(brk $$0, float $$1) {
        return $$1;
    }

    @Override
    public float h() {
        float $$0 = (float)this.a.dr().h() + 1.0f;
        float $$1 = Math.min($$0, 40.0f);
        return 0.7f / $$1 / $$0;
    }
}

