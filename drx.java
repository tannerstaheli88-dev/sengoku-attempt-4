/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public class drx
extends dqh {
    private static final int d = 5;
    public static final int a = 48;
    public static final int b = 48;
    public static final String c = "author";
    @Nullable
    private akr e;
    private String f = "";
    private String g = "";
    private jd h = new jd(0, 1, 0);
    private kh i = kh.g;
    private dkv j = dkv.a;
    private dmm k = dmm.a;
    private dum l;
    private boolean m = true;
    private boolean q;
    private boolean r;
    private boolean s = true;
    private float t = 1.0f;
    private long u;

    public drx(jd $$0, dtc $$1) {
        super(dqj.u, $$0, $$1);
        this.l = $$1.c(dnx.b);
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        $$0.a("name", this.c());
        $$0.a(c, this.f);
        $$0.a("metadata", this.g);
        $$0.a("posX", this.h.u());
        $$0.a("posY", this.h.v());
        $$0.a("posZ", this.h.w());
        $$0.a("sizeX", this.i.u());
        $$0.a("sizeY", this.i.v());
        $$0.a("sizeZ", this.i.w());
        $$0.a("rotation", this.k.toString());
        $$0.a("mirror", this.j.toString());
        $$0.a("mode", this.l.toString());
        $$0.a("ignoreEntities", this.m);
        $$0.a("powered", this.q);
        $$0.a("showair", this.r);
        $$0.a("showboundingbox", this.s);
        $$0.a("integrity", this.t);
        $$0.a("seed", this.u);
    }

    @Override
    protected void a(ub $$0, jo.a $$1) {
        super.a($$0, $$1);
        this.a($$0.l("name"));
        this.f = $$0.l(c);
        this.g = $$0.l("metadata");
        int $$2 = ayo.a($$0.h("posX"), -48, 48);
        int $$3 = ayo.a($$0.h("posY"), -48, 48);
        int $$4 = ayo.a($$0.h("posZ"), -48, 48);
        this.h = new jd($$2, $$3, $$4);
        int $$5 = ayo.a($$0.h("sizeX"), 0, 48);
        int $$6 = ayo.a($$0.h("sizeY"), 0, 48);
        int $$7 = ayo.a($$0.h("sizeZ"), 0, 48);
        this.i = new kh($$5, $$6, $$7);
        try {
            this.k = dmm.valueOf($$0.l("rotation"));
        }
        catch (IllegalArgumentException $$8) {
            this.k = dmm.a;
        }
        try {
            this.j = dkv.valueOf($$0.l("mirror"));
        }
        catch (IllegalArgumentException $$9) {
            this.j = dkv.a;
        }
        try {
            this.l = dum.valueOf($$0.l("mode"));
        }
        catch (IllegalArgumentException $$10) {
            this.l = dum.d;
        }
        this.m = $$0.q("ignoreEntities");
        this.q = $$0.q("powered");
        this.r = $$0.q("showair");
        this.s = $$0.q("showboundingbox");
        this.t = $$0.e("integrity") ? $$0.j("integrity") : 1.0f;
        this.u = $$0.i("seed");
        this.G();
    }

    private void G() {
        if (this.n == null) {
            return;
        }
        jd $$0 = this.aD_();
        dtc $$1 = this.n.a_($$0);
        if ($$1.a(dga.pa)) {
            this.n.a($$0, (dtc)$$1.a(dnx.b, this.l), 2);
        }
    }

    public acb b() {
        return acb.a(this);
    }

    @Override
    public ub a(jo.a $$0) {
        return this.e($$0);
    }

    public boolean a(cmx $$0) {
        if (!$$0.gv()) {
            return false;
        }
        if ($$0.cN().B) {
            $$0.a(this);
        }
        return true;
    }

    public String c() {
        return this.e == null ? "" : this.e.toString();
    }

    public boolean d() {
        return this.e != null;
    }

    public void a(@Nullable String $$0) {
        this.a(azl.b($$0) ? null : akr.c($$0));
    }

    public void a(@Nullable akr $$0) {
        this.e = $$0;
    }

    public void a(btn $$0) {
        this.f = $$0.ah().getString();
    }

    public jd f() {
        return this.h;
    }

    public void a(jd $$0) {
        this.h = $$0;
    }

    public kh j() {
        return this.i;
    }

    public void a(kh $$0) {
        this.i = $$0;
    }

    public dkv k() {
        return this.j;
    }

    public void a(dkv $$0) {
        this.j = $$0;
    }

    public dmm l() {
        return this.k;
    }

    public void a(dmm $$0) {
        this.k = $$0;
    }

    public String u() {
        return this.g;
    }

    public void b(String $$0) {
        this.g = $$0;
    }

    public dum v() {
        return this.l;
    }

    public void a(dum $$0) {
        this.l = $$0;
        dtc $$1 = this.n.a_(this.aD_());
        if ($$1.a(dga.pa)) {
            this.n.a(this.aD_(), (dtc)$$1.a(dnx.b, $$0), 2);
        }
    }

    public boolean w() {
        return this.m;
    }

    public void a(boolean $$0) {
        this.m = $$0;
    }

    public float x() {
        return this.t;
    }

    public void a(float $$0) {
        this.t = $$0;
    }

    public long y() {
        return this.u;
    }

    public void a(long $$0) {
        this.u = $$0;
    }

    public boolean z() {
        if (this.l != dum.a) {
            return false;
        }
        jd $$0 = this.aD_();
        int $$12 = 80;
        jd $$2 = new jd($$0.u() - 80, this.n.I_(), $$0.w() - 80);
        jd $$3 = new jd($$0.u() + 80, this.n.am() - 1, $$0.w() + 80);
        Stream<jd> $$4 = this.a($$2, $$3);
        return drx.a($$0, $$4).filter($$1 -> {
            int $$2 = $$1.k() - $$1.h();
            int $$3 = $$1.l() - $$1.i();
            int $$4 = $$1.m() - $$1.j();
            if ($$2 > 1 && $$3 > 1 && $$4 > 1) {
                this.h = new jd($$1.h() - $$0.u() + 1, $$1.i() - $$0.v() + 1, $$1.j() - $$0.w() + 1);
                this.i = new kh($$2 - 1, $$3 - 1, $$4 - 1);
                this.e();
                dtc $$5 = this.n.a_($$0);
                this.n.a($$0, $$5, $$5, 3);
                return true;
            }
            return false;
        }).isPresent();
    }

    private Stream<jd> a(jd $$02, jd $$1) {
        return jd.d($$02, $$1).filter($$0 -> this.n.a_((jd)$$0).a(dga.pa)).map(this.n::c_).filter($$0 -> $$0 instanceof drx).map($$0 -> (drx)$$0).filter($$0 -> $$0.l == dum.c && Objects.equals(this.e, $$0.e)).map(dqh::aD_);
    }

    private static Optional<ejj> a(jd $$0, Stream<jd> $$1) {
        Iterator $$2 = $$1.iterator();
        if (!$$2.hasNext()) {
            return Optional.empty();
        }
        jd $$3 = (jd)$$2.next();
        ejj $$4 = new ejj($$3);
        if ($$2.hasNext()) {
            $$2.forEachRemaining($$4::a);
        } else {
            $$4.a($$0);
        }
        return Optional.of($$4);
    }

    public boolean A() {
        if (this.l != dum.a) {
            return false;
        }
        return this.b(true);
    }

    /*
     * WARNING - void declaration
     */
    public boolean b(boolean $$0) {
        void $$6;
        if (this.e == null) {
            return false;
        }
        jd $$1 = this.aD_().a(this.h);
        aqu $$2 = (aqu)this.n;
        enu $$3 = $$2.q();
        try {
            ent $$4 = $$3.a(this.e);
        }
        catch (aa $$5) {
            return false;
        }
        $$6.a(this.n, $$1, this.i, !this.m, dga.kN);
        $$6.a(this.f);
        if ($$0) {
            try {
                return $$3.c(this.e);
            }
            catch (aa $$7) {
                return false;
            }
        }
        return true;
    }

    public static ayw b(long $$0) {
        if ($$0 == 0L) {
            return ayw.a(ad.c());
        }
        return ayw.a($$0);
    }

    public boolean a(aqu $$0) {
        if (this.l != dum.b || this.e == null) {
            return false;
        }
        ent $$1 = $$0.q().b(this.e).orElse(null);
        if ($$1 == null) {
            return false;
        }
        if ($$1.a().equals(this.i)) {
            this.a($$0, $$1);
            return true;
        }
        this.a($$1);
        return false;
    }

    public boolean b(aqu $$0) {
        ent $$1 = this.d($$0);
        if ($$1 == null) {
            return false;
        }
        this.a($$1);
        return true;
    }

    private void a(ent $$0) {
        this.f = !azl.b($$0.b()) ? $$0.b() : "";
        this.i = $$0.a();
        this.e();
    }

    public void c(aqu $$0) {
        ent $$1 = this.d($$0);
        if ($$1 != null) {
            this.a($$0, $$1);
        }
    }

    @Nullable
    private ent d(aqu $$0) {
        if (this.e == null) {
            return null;
        }
        return $$0.q().b(this.e).orElse(null);
    }

    private void a(aqu $$0, ent $$1) {
        this.a($$1);
        enp $$2 = new enp().a(this.j).a(this.k).a(this.m);
        if (this.t < 1.0f) {
            $$2.b().a(new emw(ayo.a(this.t, 0.0f, 1.0f))).a(drx.b(this.u));
        }
        jd $$3 = this.aD_().a(this.h);
        $$1.a($$0, $$3, $$3, $$2, drx.b(this.u), 2);
    }

    public void B() {
        if (this.e == null) {
            return;
        }
        aqu $$0 = (aqu)this.n;
        enu $$1 = $$0.q();
        $$1.d(this.e);
    }

    public boolean C() {
        if (this.l != dum.b || this.n.B || this.e == null) {
            return false;
        }
        aqu $$0 = (aqu)this.n;
        enu $$1 = $$0.q();
        try {
            return $$1.b(this.e).isPresent();
        }
        catch (aa $$2) {
            return false;
        }
    }

    public boolean D() {
        return this.q;
    }

    public void c(boolean $$0) {
        this.q = $$0;
    }

    public boolean E() {
        return this.r;
    }

    public void d(boolean $$0) {
        this.r = $$0;
    }

    public boolean F() {
        return this.s;
    }

    public void e(boolean $$0) {
        this.s = $$0;
    }

    public /* synthetic */ zg az_() {
        return this.b();
    }

    private static /* synthetic */ void a(aqu $$0, jd $$1) {
        $$0.a($$1, dga.kN.o(), 2);
    }

    public static final class a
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
            e = drx$a.a();
        }
    }
}

