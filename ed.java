/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public record ed<T>(awu<T> a, boolean b) {
    public static <T> Codec<ed<T>> a(akq<? extends jz<T>> $$0) {
        return RecordCodecBuilder.create($$1 -> $$1.group((App)awu.a($$0).fieldOf("id").forGetter(ed::a), (App)Codec.BOOL.fieldOf("expected").forGetter(ed::b)).apply((Applicative)$$1, ed::new));
    }

    public static <T> ed<T> a(awu<T> $$0) {
        return new ed<T>($$0, true);
    }

    public static <T> ed<T> b(awu<T> $$0) {
        return new ed<T>($$0, false);
    }

    public boolean a(jm<T> $$0) {
        return $$0.a(this.a) == this.b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ed.class, "tag;expected", "a", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ed.class, "tag;expected", "a", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ed.class, "tag;expected", "a", "b"}, this, $$0);
    }
}

