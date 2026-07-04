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
import java.util.stream.Stream;

public class eet
implements eei {
    public static final Codec<eet> a = RecordCodecBuilder.create($$02 -> $$02.group((App)eiv.b.fieldOf("feature_true").forGetter($$0 -> $$0.b), (App)eiv.b.fieldOf("feature_false").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, eet::new));
    public final jm<eiv> b;
    public final jm<eiv> c;

    public eet(jm<eiv> $$0, jm<eiv> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public Stream<ebq<?, ?>> e() {
        return Stream.concat(this.b.a().a(), this.c.a().a());
    }
}

