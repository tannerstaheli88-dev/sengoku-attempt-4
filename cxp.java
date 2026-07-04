/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.serialization.Codec
 */
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.function.Consumer;

public final class cxp
extends Record
implements cxy {
    private final List<wz> e;
    private final List<wz> f;
    public static final cxp a = new cxp(List.of());
    public static final int b = 256;
    private static final xw g = xw.a.a(n.f).b(true);
    public static final Codec<cxp> c = xb.g.sizeLimitedListOf(256).xmap(cxp::new, cxp::a);
    public static final yx<wk, cxp> d = xb.b.a(yv.c(256)).a(cxp::new, cxp::a);

    public cxp(List<wz> $$02) {
        this($$02, Lists.transform($$02, $$0 -> xc.a($$0.f(), g)));
    }

    public cxp(List<wz> $$0, List<wz> $$1) {
        if ($$0.size() > 256) {
            throw new IllegalArgumentException("Got " + $$0.size() + " lines, but maximum is 256");
        }
        this.e = $$0;
        this.f = $$1;
    }

    public cxp a(wz $$0) {
        return new cxp(ad.a(this.e, $$0));
    }

    @Override
    public void a(cul.b $$0, Consumer<wz> $$1, cwm $$2) {
        this.f.forEach($$1);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxp.class, "lines;styledLines", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxp.class, "lines;styledLines", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxp.class, "lines;styledLines", "e", "f"}, this, $$0);
    }

    public List<wz> a() {
        return this.e;
    }

    public List<wz> b() {
        return this.f;
    }
}

