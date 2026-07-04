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
import java.util.Optional;

public final class atf
extends Record {
    private final wz c;
    private final int d;
    private final Optional<ayg<Integer>> e;
    public static final Codec<atf> a = RecordCodecBuilder.create($$0 -> $$0.group((App)xb.a.fieldOf("description").forGetter(atf::a), (App)Codec.INT.fieldOf("pack_format").forGetter(atf::b), (App)ayg.a(Codec.INT).lenientOptionalFieldOf("supported_formats").forGetter(atf::c)).apply((Applicative)$$0, atf::new));
    public static final ate<atf> b = ate.a("pack", a);

    public atf(wz $$0, int $$1, Optional<ayg<Integer>> $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{atf.class, "description;packFormat;supportedFormats", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{atf.class, "description;packFormat;supportedFormats", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{atf.class, "description;packFormat;supportedFormats", "c", "d", "e"}, this, $$0);
    }

    public wz a() {
        return this.c;
    }

    public int b() {
        return this.d;
    }

    public Optional<ayg<Integer>> c() {
        return this.e;
    }
}

