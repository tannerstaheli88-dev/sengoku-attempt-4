/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.ImmutableBiMap
 *  com.mojang.serialization.Codec
 */
import com.google.common.base.Suppliers;
import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import com.mojang.serialization.Codec;
import java.util.Optional;
import java.util.function.Supplier;

public interface dpe
extends dgz<a> {
    public static final Supplier<BiMap<dfy, dfy>> w_ = Suppliers.memoize(() -> ImmutableBiMap.builder().put((Object)dga.qW, (Object)dga.qX).put((Object)dga.qX, (Object)dga.qY).put((Object)dga.qY, (Object)dga.qZ).put((Object)dga.rf, (Object)dga.re).put((Object)dga.re, (Object)dga.rd).put((Object)dga.rd, (Object)dga.rc).put((Object)dga.rj, (Object)dga.ri).put((Object)dga.ri, (Object)dga.rh).put((Object)dga.rh, (Object)dga.rg).put((Object)dga.rv, (Object)dga.ru).put((Object)dga.ru, (Object)dga.rt).put((Object)dga.rt, (Object)dga.rs).put((Object)dga.rr, (Object)dga.rq).put((Object)dga.rq, (Object)dga.rp).put((Object)dga.rp, (Object)dga.ro).put((Object)dga.rM, (Object)dga.rN).put((Object)dga.rN, (Object)dga.rP).put((Object)dga.rP, (Object)dga.rO).put((Object)dga.rU, (Object)dga.rV).put((Object)dga.rV, (Object)dga.rX).put((Object)dga.rX, (Object)dga.rW).put((Object)dga.sc, (Object)dga.sd).put((Object)dga.sd, (Object)dga.se).put((Object)dga.se, (Object)dga.sf).put((Object)dga.sk, (Object)dga.sl).put((Object)dga.sl, (Object)dga.sm).put((Object)dga.sm, (Object)dga.sn).build());
    public static final Supplier<BiMap<dfy, dfy>> x_ = Suppliers.memoize(() -> w_.get().inverse());

    public static Optional<dfy> a(dfy $$0) {
        return Optional.ofNullable((dfy)x_.get().get((Object)$$0));
    }

    public static dfy b(dfy $$0) {
        dfy $$1 = $$0;
        dfy $$2 = (dfy)x_.get().get((Object)$$1);
        while ($$2 != null) {
            $$1 = $$2;
            $$2 = (dfy)x_.get().get((Object)$$1);
        }
        return $$1;
    }

    public static Optional<dtc> b(dtc $$0) {
        return dpe.a($$0.b()).map($$1 -> $$1.l($$0));
    }

    public static Optional<dfy> c(dfy $$0) {
        return Optional.ofNullable((dfy)w_.get().get((Object)$$0));
    }

    public static dtc c(dtc $$0) {
        return dpe.b($$0.b()).l($$0);
    }

    @Override
    default public Optional<dtc> i_(dtc $$0) {
        return dpe.c($$0.b()).map($$1 -> $$1.l($$0));
    }

    @Override
    default public float ay_() {
        if (this.c() == a.a) {
            return 0.75f;
        }
        return 1.0f;
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("unaffected");
        public static final /* enum */ a b = new a("exposed");
        public static final /* enum */ a c = new a("weathered");
        public static final /* enum */ a d = new a("oxidized");
        public static final Codec<a> e;
        private final String f;
        private static final /* synthetic */ a[] g;

        public static a[] values() {
            return (a[])g.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0) {
            this.f = $$0;
        }

        @Override
        public String c() {
            return this.f;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            g = dpe$a.a();
            e = azk.a(a::values);
        }
    }
}

