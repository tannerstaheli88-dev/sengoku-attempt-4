/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

class ghw {
    private final Map<jd, dqh> a;
    @Nullable
    private final List<dvq<dtc>> b;
    private final boolean c;
    private final dvi d;

    ghw(dvi $$0) {
        this.d = $$0;
        this.c = $$0.F().ai();
        this.a = ImmutableMap.copyOf($$0.G());
        if ($$0 instanceof dve) {
            this.b = null;
        } else {
            dvj[] $$1 = $$0.d();
            this.b = new ArrayList<dvq<dtc>>($$1.length);
            for (dvj $$2 : $$1) {
                this.b.add($$2.c() ? null : $$2.h().d());
            }
        }
    }

    @Nullable
    public dqh a(jd $$0) {
        return this.a.get($$0);
    }

    public dtc b(jd $$0) {
        int $$1 = $$0.u();
        int $$2 = $$0.v();
        int $$3 = $$0.w();
        if (this.c) {
            dtc $$4 = null;
            if ($$2 == 60) {
                $$4 = dga.hW.o();
            }
            if ($$2 == 70) {
                $$4 = dyp.a($$1, $$3);
            }
            return $$4 == null ? dga.a.o() : $$4;
        }
        if (this.b == null) {
            return dga.a.o();
        }
        try {
            dvq<dtc> $$6;
            int $$5 = this.d.e($$2);
            if ($$5 >= 0 && $$5 < this.b.size() && ($$6 = this.b.get($$5)) != null) {
                return $$6.a($$1 & 0xF, $$2 & 0xF, $$3 & 0xF);
            }
            return dga.a.o();
        }
        catch (Throwable $$7) {
            o $$8 = o.a($$7, "Getting block state");
            p $$9 = $$8.a("Block being got");
            $$9.a("Location", () -> p.a((dcy)this.d, $$1, $$2, $$3));
            throw new z($$8);
        }
    }
}

