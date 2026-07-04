/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 *  com.mojang.serialization.Codec
 */
import com.google.common.base.Suppliers;
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.function.Supplier;

public class csf
extends cul
implements cts {
    public static final kx a = new kw(){

        @Override
        protected cuq a(ku $$0, cuq $$1) {
            return csf.a($$0, $$1) ? $$1 : super.a($$0, $$1);
        }
    };
    protected final a b;
    protected final jm<csg> c;
    private final Supplier<cxn> j;

    public static boolean a(ku $$0, cuq $$1) {
        jd $$2 = $$0.c().a($$0.d().c(did.b));
        List<bsr> $$3 = $$0.b().a(btn.class, new ewx($$2), bsw.f.and(new bsw.a($$1)));
        if ($$3.isEmpty()) {
            return false;
        }
        btn $$4 = (btn)$$3.get(0);
        bsy $$5 = $$4.h($$1);
        cuq $$6 = $$1.a(1);
        $$4.a($$5, $$6);
        if ($$4 instanceof btp) {
            ((btp)$$4).a($$5, 2.0f);
            ((btp)$$4).fR();
        }
        return true;
    }

    public csf(jm<csg> $$0, a $$1, cul.a $$2) {
        super($$2);
        this.c = $$0;
        this.b = $$1;
        did.a(this, a);
        this.j = Suppliers.memoize(() -> {
            int $$2 = ((csg)$$0.a()).a($$1);
            float $$3 = ((csg)$$0.a()).f();
            cxn.a $$4 = cxn.a();
            bsz $$5 = bsz.a($$1.a());
            akr $$6 = akr.b("armor." + $$1.b());
            $$4.a(buw.a, new buu($$6, $$2, buu.a.a), $$5);
            $$4.a(buw.b, new buu($$6, $$3, buu.a.a), $$5);
            float $$7 = ((csg)$$0.a()).g();
            if ($$7 > 0.0f) {
                $$4.a(buw.p, new buu($$6, $$7, buu.a.a), $$5);
            }
            return $$4.a();
        });
    }

    public a f() {
        return this.b;
    }

    @Override
    public int g() {
        return this.c.a().b();
    }

    public jm<csg> h() {
        return this.c;
    }

    @Override
    public boolean a(cuq $$0, cuq $$1) {
        return this.c.a().d().get().a($$1) || super.a($$0, $$1);
    }

    @Override
    public bqs<cuq> a(dcw $$0, cmx $$1, bqq $$2) {
        return this.a(this, $$0, $$1, $$2);
    }

    @Override
    public cxn j() {
        return this.j.get();
    }

    public int k() {
        return this.c.a().a(this.b);
    }

    public float l() {
        return this.c.a().f();
    }

    @Override
    public bsy m() {
        return this.b.a();
    }

    @Override
    public jm<avo> n() {
        return this.h().a().c();
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a(bsy.f, 11, "helmet");
        public static final /* enum */ a b = new a(bsy.e, 16, "chestplate");
        public static final /* enum */ a c = new a(bsy.d, 15, "leggings");
        public static final /* enum */ a d = new a(bsy.c, 13, "boots");
        public static final /* enum */ a e = new a(bsy.g, 16, "body");
        public static final Codec<a> f;
        private final bsy g;
        private final String h;
        private final int i;
        private static final /* synthetic */ a[] j;

        public static a[] values() {
            return (a[])j.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(bsy $$0, int $$1, String $$2) {
            this.g = $$0;
            this.h = $$2;
            this.i = $$1;
        }

        public int a(int $$0) {
            return this.i * $$0;
        }

        public bsy a() {
            return this.g;
        }

        public String b() {
            return this.h;
        }

        public boolean d() {
            return this == a || this == b || this == c || this == d;
        }

        @Override
        public String c() {
            return this.h;
        }

        private static /* synthetic */ a[] e() {
            return new a[]{a, b, c, d, e};
        }

        static {
            j = csf$a.e();
            f = azk.b(a::values);
        }
    }
}

