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

public final class dbn
extends Record
implements dbj {
    private final jm<dac> c;
    private final bpw d;
    public static final MapCodec<dbn> b = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dac.c.fieldOf("enchantment").forGetter(dbn::b), (App)bpw.c.fieldOf("level").forGetter(dbn::c)).apply((Applicative)$$0, dbn::new));

    public dbn(jm<dac> $$0, bpw $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    public void a(cuq $$0, dai.a $$1, ayw $$2, bqp $$3) {
        $$1.b(this.c, ayo.a(this.d.a($$2), this.c.a().d(), this.c.a().e()));
    }

    public MapCodec<dbn> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dbn.class, "enchantment;level", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dbn.class, "enchantment;level", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dbn.class, "enchantment;level", "c", "d"}, this, $$0);
    }

    public jm<dac> b() {
        return this.c;
    }

    public bpw c() {
        return this.d;
    }
}

