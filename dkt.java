/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import javax.annotation.Nullable;

public class dkt
extends dmn
implements dna {
    public static final MapCodec<dkt> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)dsr.a.fieldOf("tree").forGetter($$0 -> $$0.i), dkt.u()).apply((Applicative)$$02, dkt::new));
    public static final duc b = dts.at;
    public static final int c = 4;
    private static final exv[] j = new exv[]{dfy.a(7.0, 13.0, 7.0, 9.0, 16.0, 9.0), dfy.a(7.0, 10.0, 7.0, 9.0, 16.0, 9.0), dfy.a(7.0, 7.0, 7.0, 9.0, 16.0, 9.0), dfy.a(7.0, 3.0, 7.0, 9.0, 16.0, 9.0), dfy.a(7.0, 0.0, 7.0, 9.0, 16.0, 9.0)};
    private static final dtt k = dts.C;
    public static final dtt d = dts.j;

    public MapCodec<dkt> a() {
        return a;
    }

    public dkt(dsr $$0, dtb.d $$1) {
        super($$0, $$1);
        this.k((dtc)((dtc)((dtc)((dtc)((dtc)this.E.b()).a(f, 0)).a(b, 0)).a(k, false)).a(d, false));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{f}).a(new duf[]{b}).a(new duf[]{k}).a(new duf[]{d});
    }

    @Override
    protected boolean b(dtc $$0, dcc $$1, jd $$2) {
        return super.b($$0, $$1, $$2) || $$0.a(dga.dR);
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        boolean $$2 = $$1.a() == epf.c;
        return (dtc)((dtc)super.a($$0).a(k, $$2)).a(b, 4);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        exv $$6;
        exc $$4 = $$0.n($$1, $$2);
        if (!$$0.c(d).booleanValue()) {
            exv $$5 = j[4];
        } else {
            $$6 = j[$$0.c(b)];
        }
        return $$6.a($$4.c, $$4.d, $$4.e);
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        if (dkt.m($$0)) {
            return $$1.a_($$2.d()).a(dga.aL);
        }
        return super.a($$0, $$1, $$2);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(k).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if ($$1 == ji.b && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(k).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if (!dkt.m($$0)) {
            if ($$3.a(7) == 0) {
                this.a($$1, $$2, $$0, $$3);
            }
            return;
        }
        if (!dkt.n($$0)) {
            $$1.a($$2, (dtc)$$0.a(b), 2);
        }
    }

    @Override
    public boolean b(dcz $$0, jd $$1, dtc $$2) {
        return !dkt.m($$2) || !dkt.n($$2);
    }

    @Override
    public boolean a(dcw $$0, ayw $$1, jd $$2, dtc $$3) {
        return dkt.m($$3) ? !dkt.n($$3) : super.a($$0, $$1, $$2, $$3);
    }

    @Override
    public void a(aqu $$0, ayw $$1, jd $$2, dtc $$3) {
        if (dkt.m($$3) && !dkt.n($$3)) {
            $$0.a($$2, (dtc)$$3.a(b), 2);
        } else {
            super.a($$0, $$1, $$2, $$3);
        }
    }

    private static boolean m(dtc $$0) {
        return $$0.c(d);
    }

    private static boolean n(dtc $$0) {
        return $$0.c(b) == 4;
    }

    public static dtc c() {
        return dkt.b(0);
    }

    public static dtc b(int $$0) {
        return (dtc)((dtc)dga.E.o().a(d, true)).a(b, $$0);
    }
}

