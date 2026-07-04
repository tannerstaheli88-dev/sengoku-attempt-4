/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;

public class cbn<T extends ckd & cjq>
extends cam {
    public static final bqc a = azp.a(1, 2);
    private final T b;
    private a c = cbn$a.a;
    private final double d;
    private final float e;
    private int f;
    private int g;
    private int h;

    public cbn(T $$0, double $$1, float $$2) {
        this.b = $$0;
        this.d = $$1;
        this.e = $$2 * $$2;
        this.a(EnumSet.of(cam.a.a, cam.a.b));
    }

    @Override
    public boolean b() {
        return this.i() && this.h();
    }

    private boolean h() {
        return ((btn)this.b).b(cut.vW);
    }

    @Override
    public boolean c() {
        return this.i() && (this.b() || !((btp)this.b).N().l()) && this.h();
    }

    private boolean i() {
        return ((btp)this.b).p() != null && ((btp)this.b).p().bE();
    }

    @Override
    public void e() {
        super.e();
        ((btp)this.b).w(false);
        ((btp)this.b).h((btn)null);
        this.f = 0;
        if (((btn)this.b).fr()) {
            ((btn)this.b).fx();
            ((cjq)this.b).b(false);
            ((btn)this.b).ft().b(kq.E, cxg.a);
        }
    }

    @Override
    public boolean V_() {
        return true;
    }

    @Override
    public void a() {
        boolean $$4;
        boolean $$2;
        btn $$0 = ((btp)this.b).p();
        if ($$0 == null) {
            return;
        }
        boolean $$1 = ((btp)this.b).O().a($$0);
        boolean bl2 = $$2 = this.f > 0;
        if ($$1 != $$2) {
            this.f = 0;
        }
        this.f = $$1 ? ++this.f : --this.f;
        double $$3 = ((bsr)this.b).g($$0);
        boolean bl3 = $$4 = ($$3 > (double)this.e || this.f < 5) && this.g == 0;
        if ($$4) {
            --this.h;
            if (this.h <= 0) {
                ((btp)this.b).N().a((bsr)$$0, this.k() ? this.d : this.d * 0.5);
                this.h = a.a(((bsr)this.b).dR());
            }
        } else {
            this.h = 0;
            ((btp)this.b).N().n();
        }
        ((btp)this.b).I().a($$0, 30.0f, 30.0f);
        if (this.c == cbn$a.a) {
            if (!$$4) {
                ((btn)this.b).c(cnr.a(this.b, cut.vW));
                this.c = cbn$a.b;
                ((cjq)this.b).b(true);
            }
        } else if (this.c == cbn$a.b) {
            cuq $$6;
            int $$5;
            if (!((btn)this.b).fr()) {
                this.c = cbn$a.a;
            }
            if (($$5 = ((btn)this.b).fv()) >= ctc.b($$6 = ((btn)this.b).ft(), this.b)) {
                ((btn)this.b).fw();
                this.c = cbn$a.c;
                this.g = 20 + ((bsr)this.b).dR().a(20);
                ((cjq)this.b).b(false);
            }
        } else if (this.c == cbn$a.c) {
            --this.g;
            if (this.g == 0) {
                this.c = cbn$a.d;
            }
        } else if (this.c == cbn$a.d && $$1) {
            ((ckh)this.b).a($$0, 1.0f);
            this.c = cbn$a.a;
        }
    }

    private boolean k() {
        return this.c == cbn$a.a;
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        private static final /* synthetic */ a[] e;

        public static a[] values() {
            return (a[])e.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            e = cbn$a.a();
        }
    }
}

