/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.stream.Stream;

public final class yj
extends Record
implements yb {
    private final akr d;
    public static final MapCodec<yj> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akr.a.fieldOf("storage").forGetter(yj::b)).apply((Applicative)$$0, yj::new));
    public static final yb.a<yj> b = new yb.a<yj>(a, "storage");

    public yj(akr $$0) {
        this.d = $$0;
    }

    @Override
    public Stream<ub> a(et $$0) {
        ub $$1 = $$0.l().aL().a(this.d);
        return Stream.of($$1);
    }

    @Override
    public yb.a<?> a() {
        return b;
    }

    @Override
    public String toString() {
        return "storage=" + String.valueOf(this.d);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{yj.class, "id", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{yj.class, "id", "d"}, this, $$0);
    }

    public akr b() {
        return this.d;
    }
}

