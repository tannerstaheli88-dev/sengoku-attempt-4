/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.EnumSet;
import java.util.List;
import javax.annotation.Nullable;

public class ccd
extends ccm {
    private final cfq a;
    @Nullable
    private btn b;
    private final cef c = cef.a().a(64.0);

    public ccd(cfq $$0) {
        super($$0, false, true);
        this.a = $$0;
        this.a(EnumSet.of(cam.a.d));
    }

    @Override
    public boolean b() {
        ewx $$0 = this.a.cK().c(10.0, 8.0, 10.0);
        List<cmk> $$1 = this.a.dO().a(cmk.class, this.c, this.a, $$0);
        List<cmx> $$2 = this.a.dO().a(this.c, this.a, $$0);
        for (btn btn2 : $$1) {
            cmk $$4 = (cmk)btn2;
            for (cmx $$5 : $$2) {
                int $$6 = $$4.f($$5);
                if ($$6 > -100) continue;
                this.b = $$5;
            }
        }
        if (this.b == null) {
            return false;
        }
        return !(this.b instanceof cmx) || !this.b.R_() && !((cmx)this.b).f();
    }

    @Override
    public void d() {
        this.a.h(this.b);
        super.d();
    }
}

