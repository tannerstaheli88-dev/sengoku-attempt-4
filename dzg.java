/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Function;

public final class dzg
extends Record {
    private final int g;
    private final int h;
    private final int i;
    private final int j;
    public static final Codec<dzg> a = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.intRange((int)dwy.e, (int)dwy.d).fieldOf("min_y").forGetter(dzg::c), (App)Codec.intRange((int)0, (int)dwy.c).fieldOf("height").forGetter(dzg::d), (App)Codec.intRange((int)1, (int)4).fieldOf("size_horizontal").forGetter(dzg::e), (App)Codec.intRange((int)1, (int)4).fieldOf("size_vertical").forGetter(dzg::f)).apply((Applicative)$$0, dzg::new)).comapFlatMap(dzg::a, Function.identity());
    protected static final dzg b = dzg.a(-64, 384, 1, 2);
    protected static final dzg c = dzg.a(0, 128, 1, 2);
    protected static final dzg d = dzg.a(0, 128, 2, 1);
    protected static final dzg e = dzg.a(-64, 192, 1, 2);
    protected static final dzg f = dzg.a(0, 256, 2, 1);

    public dzg(int $$0, int $$1, int $$2, int $$3) {
        this.g = $$0;
        this.h = $$1;
        this.i = $$2;
        this.j = $$3;
    }

    private static DataResult<dzg> a(dzg $$0) {
        if ($$0.c() + $$0.d() > dwy.d + 1) {
            return DataResult.error(() -> "min_y + height cannot be higher than: " + (dwy.d + 1));
        }
        if ($$0.d() % 16 != 0) {
            return DataResult.error(() -> "height has to be a multiple of 16");
        }
        if ($$0.c() % 16 != 0) {
            return DataResult.error(() -> "min_y has to be a multiple of 16");
        }
        return DataResult.success((Object)$$0);
    }

    public static dzg a(int $$02, int $$1, int $$2, int $$3) {
        dzg $$4 = new dzg($$02, $$1, $$2, $$3);
        dzg.a($$4).error().ifPresent($$0 -> {
            throw new IllegalStateException($$0.message());
        });
        return $$4;
    }

    public int a() {
        return jx.c(this.f());
    }

    public int b() {
        return jx.c(this.e());
    }

    public dzg a(dcy $$0) {
        int $$1 = Math.max(this.g, $$0.I_());
        int $$2 = Math.min(this.g + this.h, $$0.am()) - $$1;
        return new dzg($$1, $$2, this.i, this.j);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dzg.class, "minY;height;noiseSizeHorizontal;noiseSizeVertical", "g", "h", "i", "j"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dzg.class, "minY;height;noiseSizeHorizontal;noiseSizeVertical", "g", "h", "i", "j"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dzg.class, "minY;height;noiseSizeHorizontal;noiseSizeVertical", "g", "h", "i", "j"}, this, $$0);
    }

    public int c() {
        return this.g;
    }

    public int d() {
        return this.h;
    }

    public int e() {
        return this.i;
    }

    public int f() {
        return this.j;
    }
}

