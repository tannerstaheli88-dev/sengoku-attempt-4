/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record aak(akr a) implements aaj
{
    private final akr a;

    public static <T extends vw> yx<T, aak> a(akr $$02, int $$12) {
        return aaj.a((T $$0, B $$1) -> {}, (B $$2) -> {
            int $$3 = $$2.readableBytes();
            if ($$3 < 0 || $$3 > $$12) {
                throw new IllegalArgumentException("Payload may not be larger than " + $$12 + " bytes");
            }
            $$2.j($$3);
            return new aak($$02);
        });
    }

    public aaj.b<aak> a() {
        return new aaj.b<aak>(this.a);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aak.class, "id", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aak.class, "id", "a"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aak.class, "id", "a"}, this, $$0);
    }

    public akr b() {
        return this.a;
    }
}

