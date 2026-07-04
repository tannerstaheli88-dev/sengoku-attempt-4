/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public interface cyz<T extends czc> {
    public static final Codec<cyz<?>> h = lt.r.r().dispatch(cyz::at_, cze::a);
    public static final yx<wk, cyz<?>> i = yv.a(lu.ae).b(cyz::at_, cze::b);

    public boolean a(T var1, dcw var2);

    public cuq a(T var1, jo.a var2);

    public boolean a(int var1, int var2);

    public cuq a(jo.a var1);

    default public jv<cuq> a(T $$0) {
        jv<cuq> $$1 = jv.a($$0.a(), cuq.l);
        for (int $$2 = 0; $$2 < $$1.size(); ++$$2) {
            cul $$3 = $$0.a($$2).g();
            if (!$$3.v()) continue;
            $$1.set($$2, new cuq($$3.u()));
        }
        return $$1;
    }

    default public jv<cyw> a() {
        return jv.a();
    }

    default public boolean as_() {
        return false;
    }

    default public boolean h() {
        return true;
    }

    default public String c() {
        return "";
    }

    default public cuq g() {
        return new cuq(dga.cA);
    }

    public cze<?> at_();

    public czf<?> e();

    default public boolean i() {
        jv<cyw> $$02 = this.a();
        return $$02.isEmpty() || $$02.stream().anyMatch($$0 -> $$0.a().length == 0);
    }
}

