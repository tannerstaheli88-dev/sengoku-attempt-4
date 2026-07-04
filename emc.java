/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class emc
extends ejr {
    public static final MapCodec<emc> d = emc.a(emc::new);

    public emc(ejr.c $$0) {
        super($$0);
    }

    @Override
    public Optional<ejr.b> a(ejr.a $$0) {
        int $$12 = $$0.h().a(9);
        int $$2 = $$0.h().b(9);
        Set<jm<ddw>> $$3 = $$0.c().a($$12, $$0.b().f(), $$2, 29, $$0.d().b());
        for (jm<ddw> $$4 : $$3) {
            if ($$4.a(awd.X)) continue;
            return Optional.empty();
        }
        return emc.a($$0, dyy.a.c, (ekj $$1) -> emc.a($$1, $$0));
    }

    private static ejv a(dcd $$0, dzx $$1) {
        int $$2 = $$0.d() - 29;
        int $$3 = $$0.e() - 29;
        ji $$4 = ji.c.a.a($$1);
        return new emb.h($$1, $$2, $$3, $$4);
    }

    private static void a(ekj $$0, ejr.a $$1) {
        $$0.a(emc.a($$1.h(), $$1.f()));
    }

    public static ekg a(dcd $$0, long $$1, ekg $$2) {
        if ($$2.a()) {
            return $$2;
        }
        dzx $$3 = new dzx(new dyz(dzn.a()));
        $$3.c($$1, $$0.e, $$0.f);
        ejv $$4 = $$2.c().get(0);
        ejj $$5 = $$4.f();
        int $$6 = $$5.h();
        int $$7 = $$5.j();
        ji $$8 = ji.c.a.a($$3);
        ji $$9 = Objects.requireNonNullElse($$4.i(), $$8);
        emb.h $$10 = new emb.h($$3, $$6, $$7, $$9);
        ekj $$11 = new ekj();
        $$11.a($$10);
        return $$11.a();
    }

    @Override
    public eka<?> e() {
        return eka.j;
    }
}

