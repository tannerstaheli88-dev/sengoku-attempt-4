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

public final class dwz
extends Record {
    private final jm<dwy> e;
    private final duz f;
    public static final Codec<dwz> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dwy.k.fieldOf("type").forGetter(dwz::a), (App)duz.a.fieldOf("generator").forGetter(dwz::b)).apply((Applicative)$$0, $$0.stable(dwz::new)));
    public static final akq<dwz> b = akq.a(lu.bb, akr.b("overworld"));
    public static final akq<dwz> c = akq.a(lu.bb, akr.b("the_nether"));
    public static final akq<dwz> d = akq.a(lu.bb, akr.b("the_end"));

    public dwz(jm<dwy> $$0, duz $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dwz.class, "type;generator", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dwz.class, "type;generator", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dwz.class, "type;generator", "e", "f"}, this, $$0);
    }

    public jm<dwy> a() {
        return this.e;
    }

    public duz b() {
        return this.f;
    }
}

