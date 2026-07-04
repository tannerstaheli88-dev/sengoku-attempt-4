/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import javax.annotation.Nullable;

public class dqx
extends dqh
implements bqz,
eyn.a {
    public static final String d = "sherds";
    public static final String e = "item";
    public static final int f = 1;
    public long g;
    @Nullable
    public a h;
    private drm k;
    private cuq l = cuq.l;
    @Nullable
    protected akq<erw> i;
    protected long j;

    public dqx(jd $$0, dtc $$1) {
        super(dqj.O, $$0, $$1);
        this.k = drm.a;
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        this.k.a($$0);
        if (!this.c_($$0) && !this.l.e()) {
            $$0.a(e, this.l.a($$1));
        }
    }

    @Override
    protected void a(ub $$0, jo.a $$1) {
        super.a($$0, $$1);
        this.k = drm.b($$0);
        if (!this.b_($$0)) {
            this.l = $$0.b(e, 10) ? cuq.a($$1, (uy)$$0.p(e)).orElse(cuq.l) : cuq.l;
        }
    }

    public acb j() {
        return acb.a(this);
    }

    @Override
    public ub a(jo.a $$0) {
        return this.e($$0);
    }

    public ji k() {
        return this.n().c(dts.R);
    }

    public drm l() {
        return this.k;
    }

    public void c(cuq $$0) {
        this.a($$0);
    }

    public cuq u() {
        cuq $$0 = cut.eC.w();
        $$0.b(this.s());
        return $$0;
    }

    public static cuq a(drm $$0) {
        cuq $$1 = cut.eC.w();
        $$1.b(kq.aa, $$0);
        return $$1;
    }

    @Override
    @Nullable
    public akq<erw> aB_() {
        return this.i;
    }

    @Override
    public void a(@Nullable akq<erw> $$0) {
        this.i = $$0;
    }

    @Override
    public long aC_() {
        return this.j;
    }

    @Override
    public void a(long $$0) {
        this.j = $$0;
    }

    @Override
    protected void a(km.a $$0) {
        super.a($$0);
        $$0.a(kq.aa, this.k);
        $$0.a(kq.ab, cxo.a(List.of(this.l)));
    }

    @Override
    protected void a(dqh.b $$0) {
        super.a($$0);
        this.k = $$0.a(kq.aa, drm.a);
        this.l = $$0.a(kq.ab, cxo.a).a();
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        $$0.r(d);
        $$0.r(e);
    }

    @Override
    public cuq f() {
        this.e_((cmx)null);
        return this.l;
    }

    @Override
    public cuq c(int $$0) {
        this.e_((cmx)null);
        cuq $$1 = this.l.a($$0);
        if (this.l.e()) {
            this.l = cuq.l;
        }
        return $$1;
    }

    @Override
    public void b(cuq $$0) {
        this.e_((cmx)null);
        this.l = $$0;
    }

    @Override
    public dqh v() {
        return this;
    }

    public void a(a $$0) {
        if (this.n == null || this.n.x_()) {
            return;
        }
        this.n.a(this.aD_(), this.n().b(), 1, $$0.ordinal());
    }

    @Override
    public boolean a_(int $$0, int $$1) {
        if (this.n != null && $$0 == 1 && $$1 >= 0 && $$1 < a.values().length) {
            this.g = this.n.Z();
            this.h = a.values()[$$1];
            return true;
        }
        return super.a_($$0, $$1);
    }

    public /* synthetic */ zg az_() {
        return this.j();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(7);
        public static final /* enum */ a b = new a(10);
        public final int c;
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(int $$0) {
            this.c = $$0;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            d = dqx$a.a();
        }
    }
}

