/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.EnumSet;
import java.util.List;
import javax.annotation.Nullable;

public class cce
extends ccm {
    private static final cef a = cef.a().d().e();
    private static final int b = 10;
    private boolean c;
    private int d;
    private final Class<?>[] i;
    @Nullable
    private Class<?>[] j;

    public cce(btw $$0, Class<?> ... $$1) {
        super($$0, true);
        this.i = $$1;
        this.a(EnumSet.of(cam.a.d));
    }

    @Override
    public boolean b() {
        int $$0 = this.e.ej();
        btn $$1 = this.e.ei();
        if ($$0 == this.d || $$1 == null) {
            return false;
        }
        if ($$1.am() == bsx.by && this.e.dO().ab().b(dcs.O)) {
            return false;
        }
        for (Class<?> $$2 : this.i) {
            if (!$$2.isAssignableFrom($$1.getClass())) continue;
            return false;
        }
        return this.a($$1, a);
    }

    public cce a(Class<?> ... $$0) {
        this.c = true;
        this.j = $$0;
        return this;
    }

    @Override
    public void d() {
        this.e.h(this.e.ei());
        this.g = this.e.p();
        this.d = this.e.ej();
        this.h = 300;
        if (this.c) {
            this.h();
        }
        super.d();
    }

    protected void h() {
        double $$0 = this.l();
        ewx $$1 = ewx.a(this.e.dm()).c($$0, 10.0, $$0);
        List<bsr> $$2 = this.e.dO().a(this.e.getClass(), $$1, bsw.f);
        for (btp btp2 : $$2) {
            if (this.e == btp2 || btp2.p() != null || this.e instanceof bul && ((bul)this.e).T_() != ((bul)btp2).T_() || btp2.s(this.e.ei())) continue;
            if (this.j != null) {
                boolean $$4 = false;
                for (Class<?> $$5 : this.j) {
                    if (btp2.getClass() != $$5) continue;
                    $$4 = true;
                    break;
                }
                if ($$4) continue;
            }
            this.a(btp2, this.e.ei());
        }
    }

    protected void a(btp $$0, btn $$1) {
        $$0.h($$1);
    }
}

