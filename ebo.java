/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 */
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.stream.IntStream;

public class ebo
extends ece<eep> {
    public ebo(Codec<eep> $$0) {
        super($$0);
    }

    @Override
    public boolean a(ecg<eep> $$0) {
        ayw $$1 = $$0.d();
        dds $$2 = $$0.b();
        dcd $$3 = new dcd($$0.e());
        IntArrayList $$4 = ad.a(IntStream.rangeClosed($$3.d(), $$3.f()), $$1);
        IntArrayList $$5 = ad.a(IntStream.rangeClosed($$3.e(), $$3.g()), $$1);
        jd.a $$6 = new jd.a();
        for (Integer $$7 : $$4) {
            for (Integer $$8 : $$5) {
                $$6.d($$7, 0, $$8);
                jd $$9 = $$2.a(dyy.a.f, (jd)$$6);
                if (!$$2.u($$9) && !$$2.a_($$9).k($$2, $$9).c()) continue;
                $$2.a($$9, dga.cv.o(), 2);
                bqz.a($$2, $$1, $$9, ern.b);
                dtc $$10 = dga.cp.o();
                for (ji $$11 : ji.c.a) {
                    jd $$12 = $$9.a($$11);
                    if (!$$10.a($$2, $$12)) continue;
                    $$2.a($$12, $$10, 2);
                }
                return true;
            }
        }
        return false;
    }
}

