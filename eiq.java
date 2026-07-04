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

public class eiq
extends eiy {
    public static final MapCodec<eiq> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)ehx.c.fieldOf("height").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, eiq::new));
    private final ehx c;

    private eiq(ehx $$0) {
        this.c = $$0;
    }

    public static eiq a(ehx $$0) {
        return new eiq($$0);
    }

    public static eiq a(dzs $$0, dzs $$1) {
        return eiq.a(eia.a($$0, $$1));
    }

    public static eiq b(dzs $$0, dzs $$1) {
        return eiq.a(ehz.a($$0, $$1));
    }

    @Override
    public Stream<jd> a_(eiw $$0, ayw $$1, jd $$2) {
        return Stream.of($$2.h(this.c.a($$1, $$0)));
    }

    @Override
    public eiz<?> b() {
        return eiz.l;
    }
}

