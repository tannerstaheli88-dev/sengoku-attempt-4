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

public record daa<T>(T a, Optional<evc> b) {
    public static Codec<evc> a(eul $$0) {
        return evc.e.validate($$1 -> {
            ayu.a $$2 = new ayu.a();
            erx $$3 = new erx($$2, $$0);
            $$1.a($$3);
            return $$2.b().map($$0 -> DataResult.error(() -> "Validation error in enchantment effect condition: " + $$0)).orElseGet(() -> DataResult.success((Object)$$1));
        });
    }

    public static <T> Codec<daa<T>> a(Codec<T> $$0, eul $$1) {
        return RecordCodecBuilder.create($$2 -> $$2.group((App)$$0.fieldOf("effect").forGetter(daa::a), (App)daa.a($$1).optionalFieldOf("requirements").forGetter(daa::b)).apply((Applicative)$$2, daa::new));
    }

    public boolean a(err $$0) {
        if (this.b.isEmpty()) {
            return true;
        }
        return this.b.get().test($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{daa.class, "effect;requirements", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{daa.class, "effect;requirements", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{daa.class, "effect;requirements", "a", "b"}, this, $$0);
    }
}

