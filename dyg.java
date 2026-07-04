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
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;

public final class dyg
extends Record {
    private final jm<dxz> b;
    private final float c;
    private final exc d;
    @Nullable
    private final UUID e;
    @Nullable
    private final UUID f;
    @Nullable
    private final bsr g;
    public static final Codec<dyg> a = RecordCodecBuilder.create($$02 -> $$02.group((App)dxz.aj.fieldOf("game_event").forGetter(dyg::a), (App)Codec.floatRange((float)0.0f, (float)Float.MAX_VALUE).fieldOf("distance").forGetter(dyg::b), (App)exc.a.fieldOf("pos").forGetter(dyg::c), (App)kg.a.lenientOptionalFieldOf("source").forGetter($$0 -> Optional.ofNullable($$0.d())), (App)kg.a.lenientOptionalFieldOf("projectile_owner").forGetter($$0 -> Optional.ofNullable($$0.e()))).apply((Applicative)$$02, ($$0, $$1, $$2, $$3, $$4) -> new dyg((jm<dxz>)$$0, $$1.floatValue(), (exc)$$2, $$3.orElse(null), $$4.orElse(null))));

    public dyg(jm<dxz> $$0, float $$1, exc $$2, @Nullable UUID $$3, @Nullable UUID $$4) {
        this($$0, $$1, $$2, $$3, $$4, null);
    }

    public dyg(jm<dxz> $$0, float $$1, exc $$2, @Nullable bsr $$3) {
        this($$0, $$1, $$2, $$3 == null ? null : $$3.cz(), dyg.a($$3), $$3);
    }

    public dyg(jm<dxz> $$0, float $$1, exc $$2, @Nullable UUID $$3, @Nullable UUID $$4, @Nullable bsr $$5) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
    }

    @Nullable
    private static UUID a(@Nullable bsr $$0) {
        cnp $$1;
        if ($$0 instanceof cnp && ($$1 = (cnp)$$0).s() != null) {
            return $$1.s().cz();
        }
        return null;
    }

    public Optional<bsr> a(aqu $$0) {
        return Optional.ofNullable(this.g).or(() -> Optional.ofNullable(this.e).map($$0::a));
    }

    public Optional<bsr> b(aqu $$02) {
        return this.a($$02).filter($$0 -> $$0 instanceof cnp).map($$0 -> (cnp)$$0).map(cnp::s).or(() -> Optional.ofNullable(this.f).map($$02::a));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dyg.class, "gameEvent;distance;pos;uuid;projectileOwnerUuid;entity", "b", "c", "d", "e", "f", "g"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dyg.class, "gameEvent;distance;pos;uuid;projectileOwnerUuid;entity", "b", "c", "d", "e", "f", "g"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dyg.class, "gameEvent;distance;pos;uuid;projectileOwnerUuid;entity", "b", "c", "d", "e", "f", "g"}, this, $$0);
    }

    public jm<dxz> a() {
        return this.b;
    }

    public float b() {
        return this.c;
    }

    public exc c() {
        return this.d;
    }

    @Nullable
    public UUID d() {
        return this.e;
    }

    @Nullable
    public UUID e() {
        return this.f;
    }

    @Nullable
    public bsr f() {
        return this.g;
    }
}

