/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public record ftk(dzw a, jz<dwz> b, dzt c, jt<ala> d, alc e, ddr f) {
    private final dzw a;
    private final jz<dwz> b;
    private final dzt c;
    private final jt<ala> d;
    private final alc e;
    private final ddr f;

    public ftk(dzu $$0, jt<ala> $$1, alc $$2, ddr $$3) {
        this($$0.a(), $$0.b(), $$1, $$2, $$3);
    }

    public ftk(dzw $$0, dzt $$1, jt<ala> $$2, alc $$3, ddr $$4) {
        this($$0, $$2.a(ala.c).d(lu.bb), $$1, $$2.a(ala.c, new ka.b[0]), $$3, $$4);
    }

    public ftk a(dzw $$0, dzt $$1) {
        return new ftk($$0, this.b, $$1, this.d, this.e, this.f);
    }

    public ftk a(b $$0) {
        return new ftk((dzw)$$0.apply(this.a), this.b, this.c, this.d, this.e, this.f);
    }

    public ftk a(a $$0) {
        return new ftk(this.a, this.b, (dzt)$$0.apply(this.a(), this.c), this.d, this.e, this.f);
    }

    public ka.b a() {
        return this.d.a();
    }

    public void b() {
        for (dwz $$0 : this.d()) {
            $$0.b().a();
        }
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ftk.class, "options;datapackDimensions;selectedDimensions;worldgenRegistries;dataPackResources;dataConfiguration", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ftk.class, "options;datapackDimensions;selectedDimensions;worldgenRegistries;dataPackResources;dataConfiguration", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ftk.class, "options;datapackDimensions;selectedDimensions;worldgenRegistries;dataPackResources;dataConfiguration", "a", "b", "c", "d", "e", "f"}, this, $$0);
    }

    public dzw c() {
        return this.a;
    }

    public jz<dwz> d() {
        return this.b;
    }

    public dzt e() {
        return this.c;
    }

    public jt<ala> f() {
        return this.d;
    }

    public alc g() {
        return this.e;
    }

    public ddr h() {
        return this.f;
    }

    public static interface b
    extends UnaryOperator<dzw> {
    }

    @FunctionalInterface
    public static interface a
    extends BiFunction<ka.b, dzt, dzt> {
    }
}

