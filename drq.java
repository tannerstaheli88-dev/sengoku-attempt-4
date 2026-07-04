/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.OptionalInt;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class drq
extends dqh
implements dyb.b<dyi.b>,
dyi {
    private static final Logger b = LogUtils.getLogger();
    private static final int c = 10;
    private static final int d = 20;
    private static final int e = 5;
    private static final int h = 6;
    private static final int i = 40;
    private static final int j = 90;
    private static final Int2ObjectMap<avo> k = (Int2ObjectMap)ad.a(new Int2ObjectOpenHashMap(), (? super T $$0) -> {
        $$0.put(1, (Object)avp.BR);
        $$0.put(2, (Object)avp.BS);
        $$0.put(3, (Object)avp.BT);
        $$0.put(4, (Object)avp.BQ);
    });
    private int l;
    private final dyi.d m = new a();
    private dyi.a q = new dyi.a();
    private final dyi.b r = new dyi.b(this);

    public drq(jd $$0, dtc $$1) {
        super(dqj.L, $$0, $$1);
    }

    @Override
    public dyi.a gm() {
        return this.q;
    }

    @Override
    public dyi.d gn() {
        return this.m;
    }

    @Override
    protected void a(ub $$02, jo.a $$1) {
        super.a($$02, $$1);
        if ($$02.b("warning_level", 99)) {
            this.l = $$02.h("warning_level");
        }
        akp<uy> $$2 = $$1.a(up.a);
        if ($$02.b("listener", 10)) {
            dyi.a.a.parse($$2, (Object)$$02.p("listener")).resultOrPartial($$0 -> b.error("Failed to parse vibration listener for Sculk Shrieker: '{}'", $$0)).ifPresent($$0 -> {
                this.q = $$0;
            });
        }
    }

    @Override
    protected void b(ub $$02, jo.a $$12) {
        super.b($$02, $$12);
        $$02.a("warning_level", this.l);
        akp<uy> $$2 = $$12.a(up.a);
        dyi.a.a.encodeStart($$2, (Object)this.q).resultOrPartial($$0 -> b.error("Failed to encode vibration listener for Sculk Shrieker: '{}'", $$0)).ifPresent($$1 -> $$02.a("listener", (uy)$$1));
    }

    @Nullable
    public static aqv a(@Nullable bsr $$0) {
        cjh $$5;
        cnp $$3;
        bsr bsr2;
        btn btn2;
        if ($$0 instanceof aqv) {
            aqv $$1 = (aqv)$$0;
            return $$1;
        }
        if ($$0 != null && (btn2 = $$0.cQ()) instanceof aqv) {
            aqv $$2 = (aqv)btn2;
            return $$2;
        }
        if ($$0 instanceof cnp && (bsr2 = ($$3 = (cnp)$$0).s()) instanceof aqv) {
            aqv $$4 = (aqv)bsr2;
            return $$4;
        }
        if ($$0 instanceof cjh && (bsr2 = ($$5 = (cjh)$$0).s()) instanceof aqv) {
            aqv $$6 = (aqv)bsr2;
            return $$6;
        }
        return null;
    }

    public void a(aqu $$0, @Nullable aqv $$1) {
        if ($$1 == null) {
            return;
        }
        dtc $$2 = this.n();
        if ($$2.c(dmt.b).booleanValue()) {
            return;
        }
        this.l = 0;
        if (this.b($$0) && !this.b($$0, $$1)) {
            return;
        }
        this.a($$0, (bsr)$$1);
    }

    private boolean b(aqu $$02, aqv $$1) {
        OptionalInt $$2 = cmd.a($$02, this.aD_(), $$1);
        $$2.ifPresent($$0 -> {
            this.l = $$0;
        });
        return $$2.isPresent();
    }

    private void a(aqu $$0, @Nullable bsr $$1) {
        jd $$2 = this.aD_();
        dtc $$3 = this.n();
        $$0.a($$2, (dtc)$$3.a(dmt.b, true), 2);
        $$0.a($$2, $$3.b(), 90);
        $$0.c(3007, $$2, 0);
        $$0.a(dxz.N, $$2, dxz.a.a($$1));
    }

    private boolean b(aqu $$0) {
        return this.n().c(dmt.d) != false && $$0.al() != bqo.a && $$0.ab().b(dcs.M);
    }

    public void a(aqu $$0) {
        if (this.b($$0) && this.l > 0) {
            if (!this.c($$0)) {
                this.b((dcw)$$0);
            }
            cmb.a($$0, exc.b(this.aD_()), null, 40);
        }
    }

    private void b(dcw $$0) {
        avo $$1 = (avo)k.get(this.l);
        if ($$1 != null) {
            jd $$2 = this.aD_();
            int $$3 = $$2.u() + ayo.b($$0.z, -10, 10);
            int $$4 = $$2.v() + ayo.b($$0.z, -10, 10);
            int $$5 = $$2.w() + ayo.b($$0.z, -10, 10);
            $$0.a(null, (double)$$3, (double)$$4, (double)$$5, $$1, avq.f, 5.0f, 1.0f);
        }
    }

    private boolean c(aqu $$0) {
        if (this.l < 4) {
            return false;
        }
        return azh.a(bsx.bm, btr.k, $$0, this.aD_(), 20, 5, 6, azh.a.b).isPresent();
    }

    public dyi.b b() {
        return this.r;
    }

    @Override
    public /* synthetic */ dyb c() {
        return this.b();
    }

    class a
    implements dyi.d {
        private static final int b = 8;
        private final dyd c;

        public a() {
            this.c = new dxv(drq.this.o);
        }

        @Override
        public int a() {
            return 8;
        }

        @Override
        public dyd b() {
            return this.c;
        }

        @Override
        public awu<dxz> c() {
            return awl.c;
        }

        @Override
        public boolean a(aqu $$0, jd $$1, jm<dxz> $$2, dxz.a $$3) {
            return drq.this.n().c(dmt.b) == false && drq.a($$3.a()) != null;
        }

        @Override
        public void a(aqu $$0, jd $$1, jm<dxz> $$2, @Nullable bsr $$3, @Nullable bsr $$4, float $$5) {
            drq.this.a($$0, drq.a($$4 != null ? $$4 : $$3));
        }

        @Override
        public void e() {
            drq.this.e();
        }

        @Override
        public boolean f() {
            return true;
        }
    }
}

