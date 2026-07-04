/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;

public class cbv
extends cam {
    private final cmf a;

    public cbv(cmf $$0) {
        this.a = $$0;
        this.a(EnumSet.of(cam.a.c, cam.a.a));
    }

    @Override
    public boolean b() {
        if (!this.a.bE()) {
            return false;
        }
        if (this.a.bf()) {
            return false;
        }
        if (!this.a.aF()) {
            return false;
        }
        if (this.a.U) {
            return false;
        }
        cmx $$0 = this.a.gk();
        if ($$0 == null) {
            return false;
        }
        if (this.a.g((bsr)$$0) > 16.0) {
            return false;
        }
        return $$0.cd != null;
    }

    @Override
    public void d() {
        this.a.N().n();
    }

    @Override
    public void e() {
        this.a.a((cmx)null);
    }
}

