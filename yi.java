/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class yi
implements xa {
    private static final Logger d = LogUtils.getLogger();
    public static final MapCodec<yi> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.STRING.fieldOf("selector").forGetter(yi::b), (App)xb.a.optionalFieldOf("separator").forGetter(yi::d)).apply((Applicative)$$0, yi::new));
    public static final xa.a<yi> b = new xa.a<yi>(a, "selector");
    private final String e;
    @Nullable
    private final hi f;
    protected final Optional<wz> c;

    public yi(String $$0, Optional<wz> $$1) {
        this.e = $$0;
        this.c = $$1;
        this.f = yi.a($$0);
    }

    @Nullable
    private static hi a(String $$0) {
        hi $$1 = null;
        try {
            hj $$2 = new hj(new StringReader($$0), true);
            $$1 = $$2.t();
        }
        catch (CommandSyntaxException $$3) {
            d.warn("Invalid selector component: {}: {}", (Object)$$0, (Object)$$3.getMessage());
        }
        return $$1;
    }

    @Override
    public xa.a<?> a() {
        return b;
    }

    public String b() {
        return this.e;
    }

    @Nullable
    public hi c() {
        return this.f;
    }

    public Optional<wz> d() {
        return this.c;
    }

    @Override
    public xn a(@Nullable et $$0, @Nullable bsr $$1, int $$2) throws CommandSyntaxException {
        if ($$0 == null || this.f == null) {
            return wz.i();
        }
        Optional<xn> $$3 = xc.a($$0, this.c, $$1, $$2);
        return xc.a(this.f.b($$0), $$3, bsr::S_);
    }

    @Override
    public <T> Optional<T> a(xe.b<T> $$0, xw $$1) {
        return $$0.accept($$1, this.e);
    }

    @Override
    public <T> Optional<T> a(xe.a<T> $$0) {
        return $$0.accept(this.e);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof yi)) return false;
        yi $$1 = (yi)$$0;
        if (!this.e.equals($$1.e)) return false;
        if (!this.c.equals($$1.c)) return false;
        return true;
    }

    public int hashCode() {
        int $$0 = this.e.hashCode();
        $$0 = 31 * $$0 + this.c.hashCode();
        return $$0;
    }

    public String toString() {
        return "pattern{" + this.e + "}";
    }
}

