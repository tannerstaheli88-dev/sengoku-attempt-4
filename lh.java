/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.joml.Vector3f
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.joml.Vector3f;

public class lh
extends ln {
    public static final Vector3f a = exc.a(0xFF0000).j();
    public static final lh b = new lh(a, 1.0f);
    public static final MapCodec<lh> c = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)axw.c.fieldOf("color").forGetter($$0 -> $$0.h), (App)g.fieldOf("scale").forGetter(ln::d)).apply((Applicative)$$02, lh::new));
    public static final yx<wk, lh> d = yx.a(yv.r, $$0 -> $$0.h, yv.i, ln::d, lh::new);
    private final Vector3f h;

    public lh(Vector3f $$0, float $$1) {
        super($$1);
        this.h = $$0;
    }

    public ll<lh> a() {
        return lm.n;
    }

    public Vector3f b() {
        return this.h;
    }
}

