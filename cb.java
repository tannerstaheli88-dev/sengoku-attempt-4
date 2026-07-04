/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import javax.annotation.Nullable;

public final class cb
extends Record
implements bw {
    private final Optional<Boolean> d;
    public static final cb b = new cb(Optional.empty());
    public static final MapCodec<cb> c = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.BOOL.optionalFieldOf("in_open_water").forGetter(cb::b)).apply((Applicative)$$0, cb::new));

    public cb(Optional<Boolean> $$0) {
        this.d = $$0;
    }

    public static cb a(boolean $$0) {
        return new cb(Optional.of($$0));
    }

    public MapCodec<cb> a() {
        return bx.b;
    }

    @Override
    public boolean a(bsr $$0, aqu $$1, @Nullable exc $$2) {
        if (this.d.isEmpty()) {
            return true;
        }
        if ($$0 instanceof cnl) {
            cnl $$3 = (cnl)$$0;
            return this.d.get().booleanValue() == $$3.p();
        }
        return false;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cb.class, "inOpenWater", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cb.class, "inOpenWater", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cb.class, "inOpenWater", "d"}, this, $$0);
    }

    public Optional<Boolean> b() {
        return this.d;
    }
}

