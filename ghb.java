/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Map;

public class ghb {
    private static final Map<dqj<?>, gha<?>> a = Maps.newHashMap();

    private static <T extends dqh> void a(dqj<? extends T> $$0, gha<T> $$1) {
        a.put($$0, $$1);
    }

    public static Map<dqj<?>, ggz<?>> a(gha.a $$0) {
        ImmutableMap.Builder $$1 = ImmutableMap.builder();
        a.forEach(($$2, $$3) -> {
            try {
                $$1.put($$2, $$3.create($$0));
            }
            catch (Exception $$4) {
                throw new IllegalStateException("Failed to create model for " + String.valueOf(lt.j.b((dqj<?>)$$2)), $$4);
            }
        });
        return $$1.build();
    }

    static {
        ghb.a(dqj.h, ghn::new);
        ghb.a(dqj.i, ghj::new);
        ghb.a(dqj.j, ghp::new);
        ghb.a(dqj.k, ghl::new);
        ghb.a(dqj.b, ghf::new);
        ghb.a(dqj.d, ghf::new);
        ghb.a(dqj.c, ghf::new);
        ghb.a(dqj.m, ghi::new);
        ghb.a(dqj.D, ghk::new);
        ghb.a(dqj.n, ghs::new);
        ghb.a(dqj.v, ghr::new);
        ghb.a(dqj.o, ggv::new);
        ghb.a(dqj.p, gho::new);
        ghb.a(dqj.t, ggu::new);
        ghb.a(dqj.u, ghq::new);
        ghb.a(dqj.x, ghm::new);
        ghb.a(dqj.y, ggw::new);
        ghb.a(dqj.z, ghg::new);
        ghb.a(dqj.E, ggx::new);
        ghb.a(dqj.G, ghe::new);
        ghb.a(dqj.N, ghd::new);
        ghb.a(dqj.O, ghh::new);
        ghb.a(dqj.Q, ght::new);
        ghb.a(dqj.R, ghu::new);
    }
}

