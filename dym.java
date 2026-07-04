/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.BitSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.LongStream;
import javax.annotation.Nullable;

public final class dym {
    private static final BitSet c = new BitSet(0);
    private static final Codec<BitSet> d = Codec.LONG_STREAM.xmap($$0 -> BitSet.valueOf($$0.toArray()), $$0 -> LongStream.of($$0.toLongArray()));
    private static final Codec<dvz> e = lt.l.r().comapFlatMap($$0 -> $$0 == dvz.c ? DataResult.error(() -> "target_status cannot be empty") : DataResult.success((Object)$$0), Function.identity());
    public static final Codec<dym> a = RecordCodecBuilder.create($$02 -> $$02.group((App)e.fieldOf("target_status").forGetter(dym::a), (App)d.lenientOptionalFieldOf("missing_bedrock").forGetter($$0 -> $$0.h.isEmpty() ? Optional.empty() : Optional.of($$0.h))).apply((Applicative)$$02, dym::new));
    private static final Set<akq<ddw>> f = Set.of(ded.aa, ded.Z, ded.ab);
    public static final dcy b = new dcy(){

        @Override
        public int J_() {
            return 64;
        }

        @Override
        public int I_() {
            return -64;
        }
    };
    private final dvz g;
    private final BitSet h;

    private dym(dvz $$0, Optional<BitSet> $$1) {
        this.g = $$0;
        this.h = $$1.orElse(c);
    }

    @Nullable
    public static dym a(ub $$0) {
        dvz $$1 = dvz.a($$0.l("target_status"));
        if ($$1 == dvz.c) {
            return null;
        }
        return new dym($$1, Optional.of(BitSet.valueOf($$0.o("missing_bedrock"))));
    }

    public static void a(dvs $$0) {
        int $$12 = 4;
        jd.b(0, 0, 0, 15, 4, 15).forEach($$1 -> {
            if ($$0.a_((jd)$$1).a(dga.F)) {
                $$0.a((jd)$$1, dga.sJ.o(), false);
            }
        });
    }

    public void b(dvs $$0) {
        dcy $$12 = $$0.z();
        int $$2 = $$12.I_();
        int $$3 = $$12.am() - 1;
        for (int $$4 = 0; $$4 < 16; ++$$4) {
            for (int $$5 = 0; $$5 < 16; ++$$5) {
                if (!this.a($$4, $$5)) continue;
                jd.b($$4, $$2, $$5, $$4, $$3, $$5).forEach($$1 -> $$0.a((jd)$$1, dga.a.o(), false));
            }
        }
    }

    public dvz a() {
        return this.g;
    }

    public boolean b() {
        return !this.h.isEmpty();
    }

    public boolean a(int $$0, int $$1) {
        return this.h.get(($$1 & 0xF) * 16 + ($$0 & 0xF));
    }

    public static ddz a(ddz $$0, duy $$1) {
        if (!$$1.y()) {
            return $$0;
        }
        Predicate<akq> $$2 = f::contains;
        return ($$3, $$4, $$5, $$6) -> {
            jm<ddw> $$7 = $$0.getNoiseBiome($$3, $$4, $$5, $$6);
            if ($$7.a($$2)) {
                return $$7;
            }
            return $$1.getNoiseBiome($$3, 0, $$5);
        };
    }
}

