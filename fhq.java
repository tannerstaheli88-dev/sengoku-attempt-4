/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Maps
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public class fhq {
    private static final int a = -1;
    private final js<fhp> b = new js(32);
    private final Map<dfy, Set<duf<?>>> c = Maps.newHashMap();

    public static fhq a() {
        fhq $$02 = new fhq();
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> {
            if ($$1 == null || $$2 == null) {
                return dcu.a();
            }
            return gel.a($$1, $$0.c(dig.b) == dty.a ? $$2.e() : $$2);
        }, dga.iI, dga.iH);
        $$02.a(dig.b, dga.iI, dga.iH);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> {
            if ($$1 == null || $$2 == null) {
                return dcu.a();
            }
            return gel.a($$1, $$2);
        }, dga.i, dga.bu, dga.bt, dga.gb);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> {
            if ($$3 != 0) {
                if ($$1 == null || $$2 == null) {
                    return dcu.a();
                }
                return gel.a($$1, $$2);
            }
            return -1;
        }, dga.sB);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> dcq.a(), dga.aF);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> dcq.b(), dga.aG);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> {
            if ($$1 == null || $$2 == null) {
                return dcq.c();
            }
            return gel.b($$1, $$2);
        }, dga.aE, dga.aH, dga.aI, dga.aK, dga.ff, dga.aL);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> {
            if ($$1 == null || $$2 == null) {
                return -1;
            }
            return gel.c($$1, $$2);
        }, dga.G, dga.nd, dga.fu);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> dmb.b($$0.c(dmb.f)), dga.cw);
        $$02.a(dmb.f, dga.cw);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> {
            if ($$1 == null || $$2 == null) {
                return -1;
            }
            return gel.a($$1, $$2);
        }, dga.dS);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> -2046180, dga.fc, dga.fb);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> {
            int $$4 = $$0.c(dnv.c);
            return axy.b.a($$4 * 32, 255 - $$4 * 8, $$4 * 4);
        }, dga.fe, dga.fd);
        $$02.a(dnv.c, dga.fe, dga.fd);
        $$02.a((dtc $$0, dbz $$1, jd $$2, int $$3) -> {
            if ($$1 == null || $$2 == null) {
                return -9321636;
            }
            return -14647248;
        }, dga.fm);
        return $$02;
    }

    public int a(dtc $$0, dcw $$1, jd $$2) {
        fhp $$3 = this.b.a(lt.e.a($$0.b()));
        if ($$3 != null) {
            return $$3.getColor($$0, null, null, 0);
        }
        epi $$4 = $$0.d($$1, $$2);
        return $$4 != null ? $$4.ak : -1;
    }

    public int a(dtc $$0, @Nullable dbz $$1, @Nullable jd $$2, int $$3) {
        fhp $$4 = this.b.a(lt.e.a($$0.b()));
        return $$4 == null ? -1 : $$4.getColor($$0, $$1, $$2, $$3);
    }

    public void a(fhp $$0, dfy ... $$1) {
        for (dfy $$2 : $$1) {
            this.b.a($$0, lt.e.a($$2));
        }
    }

    private void a(Set<duf<?>> $$0, dfy ... $$1) {
        for (dfy $$2 : $$1) {
            this.c.put($$2, $$0);
        }
    }

    private void a(duf<?> $$0, dfy ... $$1) {
        this.a((Set<duf<?>>)ImmutableSet.of($$0), $$1);
    }

    public Set<duf<?>> a(dfy $$0) {
        return (Set)this.c.getOrDefault($$0, (Set<duf<?>>)ImmutableSet.of());
    }
}

