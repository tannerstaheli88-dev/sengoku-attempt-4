/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import javax.annotation.Nullable;

public class ghy {
    private final Long2ObjectMap<a> a = new Long2ObjectOpenHashMap();

    @Nullable
    public ghx a(dcw $$0, kf $$1) {
        a $$2 = this.a($$0, $$1.a(), $$1.c());
        if ($$2.a().c($$1.b())) {
            return null;
        }
        int $$3 = $$1.a() - 1;
        int $$4 = $$1.c() - 1;
        int $$5 = $$1.a() + 1;
        int $$6 = $$1.c() + 1;
        ghw[] $$7 = new ghw[9];
        for (int $$8 = $$4; $$8 <= $$6; ++$$8) {
            for (int $$9 = $$3; $$9 <= $$5; ++$$9) {
                int $$10 = ghx.a($$3, $$4, $$9, $$8);
                a $$11 = $$9 == $$1.a() && $$8 == $$1.c() ? $$2 : this.a($$0, $$9, $$8);
                $$7[$$10] = $$11.b();
            }
        }
        return new ghx($$0, $$3, $$4, $$7);
    }

    private a a(dcw $$0, int $$12, int $$2) {
        return (a)this.a.computeIfAbsent(dcd.c($$12, $$2), $$1 -> new a($$0.d(dcd.a($$1), dcd.b($$1))));
    }

    static final class a {
        private final dvi a;
        @Nullable
        private ghw b;

        a(dvi $$0) {
            this.a = $$0;
        }

        public dvi a() {
            return this.a;
        }

        public ghw b() {
            if (this.b == null) {
                this.b = new ghw(this.a);
            }
            return this.b;
        }
    }
}

