/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public final class drm
extends Record {
    private final Optional<cul> d;
    private final Optional<cul> e;
    private final Optional<cul> f;
    private final Optional<cul> g;
    public static final drm a = new drm(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty());
    public static final Codec<drm> b = lt.g.r().sizeLimitedListOf(4).xmap(drm::new, drm::a);
    public static final yx<wk, drm> c = yv.a(lu.K).a(yv.c(4)).a(drm::new, drm::a);

    private drm(List<cul> $$0) {
        this(drm.a($$0, 0), drm.a($$0, 1), drm.a($$0, 2), drm.a($$0, 3));
    }

    public drm(cul $$0, cul $$1, cul $$2, cul $$3) {
        this(List.of($$0, $$1, $$2, $$3));
    }

    public drm(Optional<cul> $$0, Optional<cul> $$1, Optional<cul> $$2, Optional<cul> $$3) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
    }

    private static Optional<cul> a(List<cul> $$0, int $$1) {
        if ($$1 >= $$0.size()) {
            return Optional.empty();
        }
        cul $$2 = $$0.get($$1);
        return $$2 == cut.qL ? Optional.empty() : Optional.of($$2);
    }

    public ub a(ub $$0) {
        if (this.equals(a)) {
            return $$0;
        }
        $$0.a("sherds", (uy)b.encodeStart((DynamicOps)up.a, (Object)this).getOrThrow());
        return $$0;
    }

    public List<cul> a() {
        return Stream.of(this.d, this.e, this.f, this.g).map($$0 -> $$0.orElse(cut.qL)).toList();
    }

    public static drm b(@Nullable ub $$0) {
        if ($$0 == null || !$$0.e("sherds")) {
            return a;
        }
        return b.parse((DynamicOps)up.a, (Object)$$0.c("sherds")).result().orElse(a);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{drm.class, "back;left;right;front", "d", "e", "f", "g"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{drm.class, "back;left;right;front", "d", "e", "f", "g"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{drm.class, "back;left;right;front", "d", "e", "f", "g"}, this, $$0);
    }

    public Optional<cul> b() {
        return this.d;
    }

    public Optional<cul> c() {
        return this.e;
    }

    public Optional<cul> d() {
        return this.f;
    }

    public Optional<cul> e() {
        return this.g;
    }
}

