/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public record dak<T>(dag a, dag b, T c, Optional<evc> d) {
    public static <S> Codec<dak<S>> a(Codec<S> $$0, eul $$1) {
        return RecordCodecBuilder.create($$2 -> $$2.group((App)dag.d.fieldOf("enchanted").forGetter(dak::a), (App)dag.d.fieldOf("affected").forGetter(dak::b), (App)$$0.fieldOf("effect").forGetter(dak::c), (App)daa.a($$1).optionalFieldOf("requirements").forGetter(dak::d)).apply((Applicative)$$2, dak::new));
    }

    public static <S> Codec<dak<S>> b(Codec<S> $$0, eul $$1) {
        return RecordCodecBuilder.create($$22 -> $$22.group((App)dag.d.validate($$0 -> $$0 != dag.b ? DataResult.success((Object)$$0) : DataResult.error(() -> "enchanted must be attacker or victim")).fieldOf("enchanted").forGetter(dak::a), (App)$$0.fieldOf("effect").forGetter(dak::c), (App)daa.a($$1).optionalFieldOf("requirements").forGetter(dak::d)).apply((Applicative)$$22, ($$0, $$1, $$2) -> new dak<Object>((dag)$$0, dag.c, $$1, (Optional<evc>)$$2)));
    }

    public boolean a(err $$0) {
        if (this.d.isEmpty()) {
            return true;
        }
        return this.d.get().test($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dak.class, "enchanted;affected;effect;requirements", "a", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dak.class, "enchanted;affected;effect;requirements", "a", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dak.class, "enchanted;affected;effect;requirements", "a", "b", "c", "d"}, this, $$0);
    }
}

