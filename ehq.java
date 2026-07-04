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

public class ehq {
    public static final Codec<ehq> a = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.intRange((int)0, (int)dwy.c).fieldOf("height").forGetter(ehq::a), (App)lt.e.r().fieldOf("block").orElse((Object)dga.a).forGetter($$0 -> $$0.b().b())).apply((Applicative)$$02, ehq::new));
    private final dfy b;
    private final int c;

    public ehq(int $$0, dfy $$1) {
        this.c = $$0;
        this.b = $$1;
    }

    public int a() {
        return this.c;
    }

    public dtc b() {
        return this.b.o();
    }

    public String toString() {
        return (String)(this.c != 1 ? this.c + "*" : "") + String.valueOf(lt.e.b(this.b));
    }
}

