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
import javax.annotation.Nullable;

public final class dr
extends Record
implements bw {
    private final boolean d;
    private final boolean e;
    public static final MapCodec<dr> b = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.BOOL.optionalFieldOf("has_raid", (Object)false).forGetter(dr::b), (App)Codec.BOOL.optionalFieldOf("is_captain", (Object)false).forGetter(dr::c)).apply((Applicative)$$0, dr::new));
    public static final dr c = new dr(false, true);

    public dr(boolean $$0, boolean $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    public MapCodec<dr> a() {
        return bx.e;
    }

    @Override
    public boolean a(bsr $$0, aqu $$1, @Nullable exc $$2) {
        if ($$0 instanceof coj) {
            coj $$3 = (coj)$$0;
            return $$3.gA() == this.d && $$3.gz() == this.e;
        }
        return false;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dr.class, "hasRaid;isCaptain", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dr.class, "hasRaid;isCaptain", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dr.class, "hasRaid;isCaptain", "d", "e"}, this, $$0);
    }

    public boolean b() {
        return this.d;
    }

    public boolean c() {
        return this.e;
    }
}

