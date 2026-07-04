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
import java.util.stream.Stream;

public class eir
extends eiy {
    public static final MapCodec<eir> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)dyy.a.g.fieldOf("heightmap").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, eir::new));
    private final dyy.a c;

    private eir(dyy.a $$0) {
        this.c = $$0;
    }

    public static eir a(dyy.a $$0) {
        return new eir($$0);
    }

    @Override
    public Stream<jd> a_(eiw $$0, ayw $$1, jd $$2) {
        int $$4;
        int $$3 = $$2.u();
        int $$5 = $$0.a(this.c, $$3, $$4 = $$2.w());
        if ($$5 > $$0.c()) {
            return Stream.of(new jd($$3, $$5, $$4));
        }
        return Stream.of(new jd[0]);
    }

    @Override
    public eiz<?> b() {
        return eiz.k;
    }
}

