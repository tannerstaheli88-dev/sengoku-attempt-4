/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public final class dbg
extends Record
implements das {
    private final jq<bsx<?>> d;
    private final boolean e;
    public static final MapCodec<dbg> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)kb.a(lu.z).fieldOf("entity").forGetter(dbg::b), (App)Codec.BOOL.optionalFieldOf("join_team", (Object)false).forGetter(dbg::c)).apply((Applicative)$$0, dbg::new));

    public dbg(jq<bsx<?>> $$0, boolean $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4) {
        jd $$5 = jd.a($$4);
        if (!dcw.l($$5)) {
            return;
        }
        Optional<jm<bsx<?>>> $$6 = this.b().a($$0.E_());
        if ($$6.isEmpty()) {
            return;
        }
        Object $$7 = $$6.get().a().a($$0, $$5, btr.k);
        if ($$7 == null) {
            return;
        }
        if ($$7 instanceof btm) {
            btm $$8 = (btm)$$7;
            btn btn2 = $$2.c();
            if (btn2 instanceof aqv) {
                aqv $$9 = (aqv)btn2;
                $$8.b($$9);
            }
        }
        if (this.e && $$3.ck() != null) {
            $$0.f().a(((bsr)$$7).cB(), $$3.ck());
        }
        ((bsr)$$7).b($$4.c, $$4.d, $$4.e, ((bsr)$$7).dE(), ((bsr)$$7).dG());
    }

    public MapCodec<dbg> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dbg.class, "entityTypes;joinTeam", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dbg.class, "entityTypes;joinTeam", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dbg.class, "entityTypes;joinTeam", "d", "e"}, this, $$0);
    }

    public jq<bsx<?>> b() {
        return this.d;
    }

    public boolean c() {
        return this.e;
    }
}

