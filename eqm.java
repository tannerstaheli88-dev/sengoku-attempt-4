/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;

public record eqm(jd c, cti d, Optional<wz> e) {
    public static final Codec<eqm> a = RecordCodecBuilder.create($$0 -> $$0.group((App)jd.a.fieldOf("pos").forGetter(eqm::c), (App)cti.q.lenientOptionalFieldOf("color", cti.a).forGetter(eqm::d), (App)xb.g.lenientOptionalFieldOf("name").forGetter(eqm::e)).apply((Applicative)$$0, eqm::new));
    public static final Codec<List<eqm>> b = a.listOf();

    @Nullable
    public static eqm a(dcc $$0, jd $$1) {
        dqh $$2 = $$0.c_($$1);
        if ($$2 instanceof dpw) {
            dpw $$3 = (dpw)$$2;
            cti $$4 = $$3.f();
            Optional<wz> $$5 = Optional.ofNullable($$3.aj());
            return new eqm($$1, $$4, $$5);
        }
        return null;
    }

    public jm<eqo> a() {
        return switch (this.d) {
            default -> throw new MatchException(null, null);
            case cti.a -> eqp.k;
            case cti.b -> eqp.l;
            case cti.c -> eqp.m;
            case cti.d -> eqp.n;
            case cti.e -> eqp.o;
            case cti.f -> eqp.p;
            case cti.g -> eqp.q;
            case cti.h -> eqp.r;
            case cti.i -> eqp.s;
            case cti.j -> eqp.t;
            case cti.k -> eqp.u;
            case cti.l -> eqp.v;
            case cti.m -> eqp.w;
            case cti.n -> eqp.x;
            case cti.o -> eqp.y;
            case cti.p -> eqp.z;
        };
    }

    public String b() {
        return "banner-" + this.c.u() + "," + this.c.v() + "," + this.c.w();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{eqm.class, "pos;color;name", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eqm.class, "pos;color;name", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eqm.class, "pos;color;name", "c", "d", "e"}, this, $$0);
    }
}

