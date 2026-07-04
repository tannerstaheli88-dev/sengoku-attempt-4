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
import java.util.List;
import java.util.stream.Stream;

public class eip
extends eiy {
    public static final MapCodec<eip> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)jd.a.listOf().fieldOf("positions").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, eip::new));
    private final List<jd> c;

    public static eip a(jd ... $$0) {
        return new eip(List.of($$0));
    }

    private eip(List<jd> $$0) {
        this.c = $$0;
    }

    @Override
    public Stream<jd> a_(eiw $$0, ayw $$1, jd $$22) {
        int $$3 = kf.a($$22.u());
        int $$4 = kf.a($$22.w());
        boolean $$5 = false;
        for (jd $$6 : this.c) {
            if (!eip.a($$3, $$4, $$6)) continue;
            $$5 = true;
            break;
        }
        if (!$$5) {
            return Stream.empty();
        }
        return this.c.stream().filter($$2 -> eip.a($$3, $$4, $$2));
    }

    private static boolean a(int $$0, int $$1, jd $$2) {
        return $$0 == kf.a($$2.u()) && $$1 == kf.a($$2.w());
    }

    @Override
    public eiz<?> b() {
        return eiz.p;
    }
}

