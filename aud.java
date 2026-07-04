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
import java.util.List;

public class aud {
    private static final Codec<aud> b = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.list(ayx.a).fieldOf("block").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, aud::new));
    public static final ate<aud> a = ate.a("filter", b);
    private final List<ayx> c;

    public aud(List<ayx> $$0) {
        this.c = List.copyOf($$0);
    }

    public boolean a(String $$0) {
        return this.c.stream().anyMatch($$1 -> $$1.a().test($$0));
    }

    public boolean b(String $$0) {
        return this.c.stream().anyMatch($$1 -> $$1.b().test($$0));
    }
}

