/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class dkh
extends der {
    public static final MapCodec<dkh> d = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)ddw.c.d.fieldOf("precipitation").forGetter($$0 -> $$0.j), (App)kj.b.fieldOf("interactions").forGetter($$0 -> $$0.c), dkh.u()).apply((Applicative)$$02, dkh::new));
    public static final int e = 1;
    public static final int f = 3;
    public static final duc g = dts.aK;
    private static final int h = 6;
    private static final double i = 3.0;
    private final ddw.c j;

    public MapCodec<dkh> a() {
        return d;
    }

    public dkh(ddw.c $$0, kj.a $$1, dtb.d $$2) {
        super($$2, $$1);
        this.j = $$0;
        this.k((dtc)((dtc)this.E.b()).a(g, 1));
    }

    @Override
    public boolean d(dtc $$0) {
        return $$0.c(g) == 3;
    }

    @Override
    protected boolean a(epd $$0) {
        return $$0 == epf.c && this.j == ddw.c.b;
    }

    @Override
    protected double b(dtc $$0) {
        return (6.0 + (double)$$0.c(g).intValue() * 3.0) / 16.0;
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, bsr $$3) {
        if (!$$1.B && $$3.bR() && this.a($$0, $$2, $$3)) {
            $$3.aD();
            if ($$3.a($$1, $$2)) {
                this.e($$0, $$1, $$2);
            }
        }
    }

    private void e(dtc $$0, dcw $$1, jd $$2) {
        if (this.j == ddw.c.c) {
            dkh.d((dtc)dga.fu.o().a(g, $$0.c(g)), $$1, $$2);
        } else {
            dkh.d($$0, $$1, $$2);
        }
    }

    public static void d(dtc $$0, dcw $$1, jd $$2) {
        int $$3 = $$0.c(g) - 1;
        dtc $$4 = $$3 == 0 ? dga.ft.o() : (dtc)$$0.a(g, $$3);
        $$1.b($$2, $$4);
        $$1.a(dxz.c, $$2, dxz.a.a($$4));
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ddw.c $$3) {
        if (!dgt.a($$1, $$3) || $$0.c(g) == 3 || $$3 != this.j) {
            return;
        }
        dtc $$4 = (dtc)$$0.a(g);
        $$1.b($$2, $$4);
        $$1.a(dxz.c, $$2, dxz.a.a($$4));
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        return $$0.c(g);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{g});
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, epd $$3) {
        if (this.d($$0)) {
            return;
        }
        dtc $$4 = (dtc)$$0.a(g, $$0.c(g) + 1);
        $$1.b($$2, $$4);
        $$1.a(dxz.c, $$2, dxz.a.a($$4));
        $$1.c(1047, $$2, 0);
    }
}

