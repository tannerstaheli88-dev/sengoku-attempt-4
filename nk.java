/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.BiConsumer;

public record nk(jo.a a) implements mx
{
    @Override
    public void generate(BiConsumer<akq<erw>, erw.a> $$0) {
        $$0.accept(ern.bc, erw.b().a(erv.a().a(evv.a(2.0f)).a((esh.a<?>)ese.a(cut.dA).a(etw.a(evv.a(1.0f)))).a((esh.a<?>)ese.a(cut.dB).a(etw.a(evv.a(1.0f))))));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{nk.class, "registries", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{nk.class, "registries", "a"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{nk.class, "registries", "a"}, this, $$0);
    }
}

