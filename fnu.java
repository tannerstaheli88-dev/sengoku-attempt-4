/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import java.util.Map;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fnu {
    private static final Logger a = LogUtils.getLogger();
    private static final Map<crc<?>, a<?, ?>> b = Maps.newHashMap();

    public static <T extends cpu> void a(crc<T> $$0, fgo $$1, int $$2, wz $$3) {
        a<T, ?> $$4 = fnu.a($$0);
        if ($$4 == null) {
            a.warn("Failed to create screen for menu type: {}", (Object)lt.p.b($$0));
            return;
        }
        $$4.a($$3, $$0, $$1, $$2);
    }

    @Nullable
    private static <T extends cpu> a<T, ?> a(crc<T> $$0) {
        return b.get($$0);
    }

    private static <M extends cpu, U extends fod> void a(crc<? extends M> $$0, a<M, U> $$1) {
        a<M, U> $$2 = b.put($$0, $$1);
        if ($$2 != null) {
            throw new IllegalStateException("Duplicate registration for " + String.valueOf(lt.p.b($$0)));
        }
    }

    public static boolean a() {
        boolean $$0 = false;
        for (crc crc2 : lt.p) {
            if (b.containsKey(crc2)) continue;
            a.debug("Menu {} has no matching screen", (Object)lt.p.b(crc2));
            $$0 = true;
        }
        return $$0;
    }

    static {
        fnu.a(crc.a, fpe::new);
        fnu.a(crc.b, fpe::new);
        fnu.a(crc.c, fpe::new);
        fnu.a(crc.d, fpe::new);
        fnu.a(crc.e, fpe::new);
        fnu.a(crc.f, fpe::new);
        fnu.a(crc.g, fpk::new);
        fnu.a(crc.h, fpf::new);
        fnu.a(crc.i, fow::new);
        fnu.a(crc.j, fox::new);
        fnu.a(crc.k, foy::new);
        fnu.a(crc.l, fpb::new);
        fnu.a(crc.m, fpg::new);
        fnu.a(crc.n, fpn::new);
        fnu.a(crc.o, fpo::new);
        fnu.a(crc.p, fpp::new);
        fnu.a(crc.q, fpr::new);
        fnu.a(crc.r, fpw::new);
        fnu.a(crc.s, fpx::new);
        fnu.a(crc.t, fpz::new);
        fnu.a(crc.u, fqc::new);
        fnu.a(crc.v, fqe::new);
        fnu.a(crc.w, fqf::new);
        fnu.a(crc.x, fpc::new);
        fnu.a(crc.y, fqg::new);
    }

    static interface a<T extends cpu, U extends fod> {
        default public void a(wz $$0, crc<T> $$1, fgo $$2, int $$3) {
            U $$4 = this.create($$1.a($$3, $$2.s.fY()), $$2.s.fY(), $$0);
            $$2.s.cd = ((fpy)$$4).D();
            $$2.a((fod)$$4);
        }

        public U create(T var1, cmw var2, wz var3);
    }
}

