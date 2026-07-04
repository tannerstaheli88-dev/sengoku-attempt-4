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

public class cml {
    public static final int a = 1;
    public static final int b = 5;
    private static final int[] e = new int[]{0, 10, 70, 150, 250};
    public static final Codec<cml> c = RecordCodecBuilder.create($$02 -> $$02.group((App)lt.w.r().fieldOf("type").orElseGet(() -> cmp.c).forGetter($$0 -> $$0.f), (App)lt.x.r().fieldOf("profession").orElseGet(() -> cmn.b).forGetter($$0 -> $$0.g), (App)Codec.INT.fieldOf("level").orElse((Object)1).forGetter($$0 -> $$0.h)).apply((Applicative)$$02, cml::new));
    public static final yx<wk, cml> d = yx.a(yv.a(lu.aw), $$0 -> $$0.f, yv.a(lu.av), $$0 -> $$0.g, yv.g, $$0 -> $$0.h, cml::new);
    private final cmp f;
    private final cmn g;
    private final int h;

    public cml(cmp $$0, cmn $$1, int $$2) {
        this.f = $$0;
        this.g = $$1;
        this.h = Math.max(1, $$2);
    }

    public cmp a() {
        return this.f;
    }

    public cmn b() {
        return this.g;
    }

    public int c() {
        return this.h;
    }

    public cml a(cmp $$0) {
        return new cml($$0, this.g, this.h);
    }

    public cml a(cmn $$0) {
        return new cml(this.f, $$0, this.h);
    }

    public cml a(int $$0) {
        return new cml(this.f, this.g, $$0);
    }

    public static int b(int $$0) {
        return cml.d($$0) ? e[$$0 - 1] : 0;
    }

    public static int c(int $$0) {
        return cml.d($$0) ? e[$$0] : 0;
    }

    public static boolean d(int $$0) {
        return $$0 >= 1 && $$0 < 5;
    }
}

