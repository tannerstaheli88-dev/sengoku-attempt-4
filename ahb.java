/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;

public final class ahb
extends Record
implements zg<agi> {
    private final int c;
    private final List<String> d;
    private final Optional<String> e;
    public static final int a = 4;
    private static final int f = 128;
    private static final int g = 8192;
    private static final int h = 200;
    public static final yx<vw, ahb> b = yx.a(yv.g, ahb::b, yv.b(8192).a(yv.c(200)), ahb::e, yv.b(128).a(yv::a), ahb::f, ahb::new);

    public ahb(int $$0, List<String> $$1, Optional<String> $$2) {
        $$1 = List.copyOf($$1);
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    @Override
    public zi<ahb> a() {
        return agg.bw;
    }

    @Override
    public void a(agi $$0) {
        $$0.a(this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ahb.class, "slot;pages;title", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ahb.class, "slot;pages;title", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ahb.class, "slot;pages;title", "c", "d", "e"}, this, $$0);
    }

    public int b() {
        return this.c;
    }

    public List<String> e() {
        return this.d;
    }

    public Optional<String> f() {
        return this.e;
    }
}

