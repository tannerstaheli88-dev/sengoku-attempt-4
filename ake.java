/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;

public interface ake<T> {
    default public void a(int $$0, int $$1, int $$2, czb<?> $$3, Iterator<T> $$4, int $$5) {
        int $$6 = $$0;
        int $$7 = $$1;
        Object $$8 = $$3.b();
        if ($$8 instanceof czh) {
            czh $$9 = (czh)$$8;
            $$6 = $$9.j();
            $$7 = $$9.k();
        }
        int $$10 = 0;
        block0: for (int $$11 = 0; $$11 < $$1; ++$$11) {
            if ($$10 == $$2) {
                ++$$10;
            }
            boolean $$12 = (float)$$7 < (float)$$1 / 2.0f;
            int $$13 = ayo.d((float)$$1 / 2.0f - (float)$$7 / 2.0f);
            if ($$12 && $$13 > $$11) {
                $$10 += $$0;
                ++$$11;
            }
            for (int $$14 = 0; $$14 < $$0; ++$$14) {
                boolean $$16;
                if (!$$4.hasNext()) {
                    return;
                }
                $$12 = (float)$$6 < (float)$$0 / 2.0f;
                $$13 = ayo.d((float)$$0 / 2.0f - (float)$$6 / 2.0f);
                int $$15 = $$6;
                boolean bl2 = $$16 = $$14 < $$6;
                if ($$12) {
                    $$15 = $$13 + $$6;
                    boolean bl3 = $$16 = $$13 <= $$14 && $$14 < $$13 + $$6;
                }
                if ($$16) {
                    this.a($$4.next(), $$10, $$5, $$14, $$11);
                } else if ($$15 == $$14) {
                    $$10 += $$0 - $$14;
                    continue block0;
                }
                ++$$10;
            }
        }
    }

    public void a(T var1, int var2, int var3, int var4, int var5);
}

