/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public class eew
implements eei {
    public static final Codec<eew> a = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.list(eeq.a.a).fieldOf("targets").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, eew::new));
    public final List<eeq.a> b;

    public eew(dtc $$0, dtc $$1) {
        this((List<eeq.a>)ImmutableList.of((Object)eeq.a(new emx($$0), $$1)));
    }

    public eew(List<eeq.a> $$0) {
        this.b = $$0;
    }
}

