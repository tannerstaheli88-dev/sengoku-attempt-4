/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Optional;

public interface dgz<T extends Enum<T>> {
    public static final int y_ = 4;

    public Optional<dtc> i_(dtc var1);

    public float ay_();

    default public void a_(dtc $$0, aqu $$1, jd $$22, ayw $$3) {
        float $$4 = 0.05688889f;
        if ($$3.i() < 0.05688889f) {
            this.c($$0, $$1, $$22, $$3).ifPresent($$2 -> $$1.b($$22, (dtc)$$2));
        }
    }

    public T c();

    default public Optional<dtc> c(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        jd $$7;
        int $$8;
        int $$4 = ((Enum)this.c()).ordinal();
        int $$5 = 0;
        int $$6 = 0;
        Iterator<jd> iterator = jd.a($$2, 4, 4, 4).iterator();
        while (iterator.hasNext() && ($$8 = ($$7 = iterator.next()).k($$2)) <= 4) {
            dfy dfy2;
            if ($$7.equals($$2) || !((dfy2 = $$1.a_($$7).b()) instanceof dgz)) continue;
            dgz $$9 = (dgz)((Object)dfy2);
            T $$10 = $$9.c();
            if (this.c().getClass() != $$10.getClass()) continue;
            int $$11 = ((Enum)$$10).ordinal();
            if ($$11 < $$4) {
                return Optional.empty();
            }
            if ($$11 > $$4) {
                ++$$6;
                continue;
            }
            ++$$5;
        }
        float $$12 = (float)($$6 + 1) / (float)($$6 + $$5 + 1);
        float $$13 = $$12 * $$12 * this.ay_();
        if ($$3.i() < $$13) {
            return this.i_($$0);
        }
        return Optional.empty();
    }
}

