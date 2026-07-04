/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;

public class cbr
extends cam {
    private final bul a;

    public cbr(bul $$0) {
        this.a = $$0;
        this.a(EnumSet.of(cam.a.c, cam.a.a));
    }

    @Override
    public boolean c() {
        return this.a.gk();
    }

    @Override
    public boolean b() {
        if (!this.a.s()) {
            return false;
        }
        if (this.a.bi()) {
            return false;
        }
        if (!this.a.aF()) {
            return false;
        }
        btn $$0 = this.a.T_();
        if ($$0 == null) {
            return true;
        }
        if (this.a.g((bsr)$$0) < 144.0 && $$0.ei() != null) {
            return false;
        }
        return this.a.gk();
    }

    @Override
    public void d() {
        this.a.N().n();
        this.a.y(true);
    }

    @Override
    public void e() {
        this.a.y(false);
    }
}

