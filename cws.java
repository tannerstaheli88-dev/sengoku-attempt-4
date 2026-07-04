/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;

public class cws
implements cpi {
    public static final Codec<jm<cws>> a = lt.h.s();
    public static final yx<wk, jm<cws>> b = yv.b(lu.ad);
    @Nullable
    private final String c;
    private final List<brz> d;
    private cpl e = cpn.f;

    public cws(brz ... $$0) {
        this((String)null, $$0);
    }

    public cws(@Nullable String $$0, brz ... $$1) {
        this.c = $$0;
        this.d = List.of($$1);
    }

    public cws a(cpj ... $$0) {
        this.e = cpn.d.a($$0);
        return this;
    }

    @Override
    public cpl i() {
        return this.e;
    }

    public static String a(Optional<jm<cws>> $$02, String $$1) {
        String $$2;
        if ($$02.isPresent() && ($$2 = $$02.get().a().c) != null) {
            return $$1 + $$2;
        }
        String $$3 = $$02.flatMap(jm::e).map($$0 -> $$0.a().a()).orElse("empty");
        return $$1 + $$3;
    }

    public List<brz> a() {
        return this.d;
    }

    public boolean b() {
        if (!this.d.isEmpty()) {
            for (brz $$0 : this.d) {
                if (!$$0.c().a().a()) continue;
                return true;
            }
        }
        return false;
    }
}

