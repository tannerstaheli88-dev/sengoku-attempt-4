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
import java.util.function.UnaryOperator;

public final class dbs
extends Record {
    private final jm<cul> d;
    private final int e;
    private final ko f;
    private final cuq g;
    public static final Codec<dbs> a = RecordCodecBuilder.create($$0 -> $$0.group((App)cuq.a.fieldOf("id").forGetter(dbs::a), (App)axw.l.fieldOf("count").orElse((Object)1).forGetter(dbs::b), (App)ko.a.optionalFieldOf("components", (Object)ko.c).forGetter(dbs::c)).apply((Applicative)$$0, dbs::new));
    public static final yx<wk, dbs> b = yx.a(yv.b(lu.K), dbs::a, yv.g, dbs::b, ko.b, dbs::c, dbs::new);
    public static final yx<wk, Optional<dbs>> c = b.a(yv::a);

    public dbs(dcv $$0) {
        this($$0, 1);
    }

    public dbs(dcv $$0, int $$1) {
        this($$0.r().o(), $$1, ko.c);
    }

    public dbs(jm<cul> $$0, int $$1, ko $$2) {
        this($$0, $$1, $$2, dbs.a($$0, $$1, $$2));
    }

    public dbs(jm<cul> $$0, int $$1, ko $$2, cuq $$3) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
    }

    public dbs a(UnaryOperator<ko.a> $$0) {
        return new dbs(this.d, this.e, ((ko.a)$$0.apply(ko.a())).a());
    }

    private static cuq a(jm<cul> $$0, int $$1, ko $$2) {
        return new cuq($$0, $$1, $$2.c());
    }

    public boolean a(cuq $$0) {
        return $$0.a(this.d) && this.f.a($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dbs.class, "item;count;components;itemStack", "d", "e", "f", "g"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dbs.class, "item;count;components;itemStack", "d", "e", "f", "g"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dbs.class, "item;count;components;itemStack", "d", "e", "f", "g"}, this, $$0);
    }

    public jm<cul> a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }

    public ko c() {
        return this.f;
    }

    public cuq d() {
        return this.g;
    }
}

