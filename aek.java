/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.shorts.ShortIterator
 *  it.unimi.dsi.fastutil.shorts.ShortSet
 */
import it.unimi.dsi.fastutil.shorts.ShortIterator;
import it.unimi.dsi.fastutil.shorts.ShortSet;
import java.util.function.BiConsumer;

public class aek
implements zg<abu> {
    public static final yx<vw, aek> a = zg.a(aek::a, aek::new);
    private static final int b = 12;
    private final kf c;
    private final short[] d;
    private final dtc[] e;

    public aek(kf $$0, ShortSet $$1, dvj $$2) {
        this.c = $$0;
        int $$3 = $$1.size();
        this.d = new short[$$3];
        this.e = new dtc[$$3];
        int $$4 = 0;
        ShortIterator shortIterator = $$1.iterator();
        while (shortIterator.hasNext()) {
            short $$5;
            this.d[$$4] = $$5 = ((Short)shortIterator.next()).shortValue();
            this.e[$$4] = $$2.a(kf.a($$5), kf.b($$5), kf.c($$5));
            ++$$4;
        }
    }

    private aek(vw $$0) {
        this.c = kf.a($$0.readLong());
        int $$1 = $$0.l();
        this.d = new short[$$1];
        this.e = new dtc[$$1];
        for (int $$2 = 0; $$2 < $$1; ++$$2) {
            long $$3 = $$0.m();
            this.d[$$2] = (short)($$3 & 0xFFFL);
            this.e[$$2] = dfy.q.a((int)($$3 >>> 12));
        }
    }

    @Override
    private void a(vw $$0) {
        $$0.b(this.c.s());
        $$0.c(this.d.length);
        for (int $$1 = 0; $$1 < this.d.length; ++$$1) {
            $$0.a((long)dfy.i(this.e[$$1]) << 12 | (long)this.d[$$1]);
        }
    }

    @Override
    public zi<aek> a() {
        return agg.an;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    @Override
    public void a(BiConsumer<jd, dtc> $$0) {
        jd.a $$1 = new jd.a();
        for (int $$2 = 0; $$2 < this.d.length; ++$$2) {
            short $$3 = this.d[$$2];
            $$1.d(this.c.d($$3), this.c.e($$3), this.c.f($$3));
            $$0.accept($$1, this.e[$$2]);
        }
    }
}

