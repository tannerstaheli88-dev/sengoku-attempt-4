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

public class duw
implements AutoCloseable {
    private final dcx a;
    private final Long2ObjectMap<dvj> b = new Long2ObjectOpenHashMap();
    @Nullable
    private dvj c;
    private long d;

    public duw(dcx $$0) {
        this.a = $$0;
    }

    @Nullable
    public dvj a(jd $$0) {
        int $$1 = this.a.e($$0.v());
        if ($$1 < 0 || $$1 >= this.a.an()) {
            return null;
        }
        long $$22 = kf.c($$0);
        if (this.c == null || this.d != $$22) {
            this.c = (dvj)this.b.computeIfAbsent($$22, $$2 -> {
                duy $$3 = this.a.a(kf.a($$0.u()), kf.a($$0.w()));
                dvj $$4 = $$3.b($$1);
                $$4.a();
                return $$4;
            });
            this.d = $$22;
        }
        return this.c;
    }

    public dtc b(jd $$0) {
        dvj $$1 = this.a($$0);
        if ($$1 == null) {
            return dga.a.o();
        }
        int $$2 = kf.b($$0.u());
        int $$3 = kf.b($$0.v());
        int $$4 = kf.b($$0.w());
        return $$1.a($$2, $$3, $$4);
    }

    @Override
    public void close() {
        for (dvj $$0 : this.b.values()) {
            $$0.b();
        }
    }
}

