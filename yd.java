/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import java.util.function.Supplier;
import javax.annotation.Nullable;

public class yd
implements xa {
    public static final MapCodec<yd> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.STRING.fieldOf("keybind").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, yd::new));
    public static final xa.a<yd> b = new xa.a<yd>(a, "keybind");
    private final String c;
    @Nullable
    private Supplier<wz> d;

    public yd(String $$0) {
        this.c = $$0;
    }

    private wz c() {
        if (this.d == null) {
            this.d = ye.a.apply(this.c);
        }
        return this.d.get();
    }

    @Override
    public <T> Optional<T> a(xe.a<T> $$0) {
        return this.c().a($$0);
    }

    @Override
    public <T> Optional<T> a(xe.b<T> $$0, xw $$1) {
        return this.c().a($$0, $$1);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof yd)) return false;
        yd $$1 = (yd)$$0;
        if (!this.c.equals($$1.c)) return false;
        return true;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "keybind{" + this.c + "}";
    }

    public String b() {
        return this.c;
    }

    @Override
    public xa.a<?> a() {
        return b;
    }
}

