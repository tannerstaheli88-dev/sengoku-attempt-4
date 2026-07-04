/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.stream.Stream;

public class eeu
implements eei {
    public static final Codec<eeu> a = RecordCodecBuilder.create($$02 -> $$02.apply2(eeu::new, (App)edy.a.listOf().fieldOf("features").forGetter($$0 -> $$0.b), (App)eiv.b.fieldOf("default").forGetter($$0 -> $$0.c)));
    public final List<edy> b;
    public final jm<eiv> c;

    public eeu(List<edy> $$0, jm<eiv> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    public Stream<ebq<?, ?>> e() {
        return Stream.concat(this.b.stream().flatMap($$0 -> $$0.b.a().a()), this.c.a().a());
    }
}

