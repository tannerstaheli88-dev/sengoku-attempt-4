/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.datafixers.DataFixUtils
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
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class yf
implements xa {
    private static final Logger d = LogUtils.getLogger();
    public static final MapCodec<yf> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.STRING.fieldOf("nbt").forGetter(yf::b), (App)Codec.BOOL.lenientOptionalFieldOf("interpret", (Object)false).forGetter(yf::c), (App)xb.a.lenientOptionalFieldOf("separator").forGetter(yf::d), (App)yb.c.forGetter(yf::e)).apply((Applicative)$$0, yf::new));
    public static final xa.a<yf> b = new xa.a<yf>(a, "nbt");
    private final boolean e;
    private final Optional<wz> f;
    private final String g;
    private final yb h;
    @Nullable
    protected final fl.g c;

    public yf(String $$0, boolean $$1, Optional<wz> $$2, yb $$3) {
        this($$0, yf.a($$0), $$1, $$2, $$3);
    }

    private yf(String $$0, @Nullable fl.g $$1, boolean $$2, Optional<wz> $$3, yb $$4) {
        this.g = $$0;
        this.c = $$1;
        this.e = $$2;
        this.f = $$3;
        this.h = $$4;
    }

    @Nullable
    private static fl.g a(String $$0) {
        try {
            return new fl().a(new StringReader($$0));
        }
        catch (CommandSyntaxException $$1) {
            return null;
        }
    }

    public String b() {
        return this.g;
    }

    public boolean c() {
        return this.e;
    }

    public Optional<wz> d() {
        return this.f;
    }

    public yb e() {
        return this.h;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof yf)) return false;
        yf $$1 = (yf)$$0;
        if (!this.h.equals($$1.h)) return false;
        if (!this.f.equals($$1.f)) return false;
        if (this.e != $$1.e) return false;
        if (!this.g.equals($$1.g)) return false;
        return true;
    }

    public int hashCode() {
        int $$0 = this.e ? 1 : 0;
        $$0 = 31 * $$0 + this.f.hashCode();
        $$0 = 31 * $$0 + this.g.hashCode();
        $$0 = 31 * $$0 + this.h.hashCode();
        return $$0;
    }

    public String toString() {
        return "nbt{" + String.valueOf(this.h) + ", interpreting=" + this.e + ", separator=" + String.valueOf(this.f) + "}";
    }

    @Override
    public xn a(@Nullable et $$02, @Nullable bsr $$13, int $$22) throws CommandSyntaxException {
        if ($$02 == null || this.c == null) {
            return wz.i();
        }
        Stream<String> $$32 = this.h.a($$02).flatMap($$0 -> {
            try {
                return this.c.a((uy)$$0).stream();
            }
            catch (CommandSyntaxException $$1) {
                return Stream.empty();
            }
        }).map(uy::s_);
        if (this.e) {
            wz $$4 = (wz)DataFixUtils.orElse(xc.a($$02, this.f, $$13, $$22), (Object)xc.c);
            return $$32.flatMap($$3 -> {
                try {
                    xn $$4 = wz.a.a($$3, (jo.a)$$02.v());
                    return Stream.of(xc.a($$02, $$4, $$13, $$22));
                }
                catch (Exception $$5) {
                    d.warn("Failed to parse component: {}", $$3, (Object)$$5);
                    return Stream.of(new xn[0]);
                }
            }).reduce(($$1, $$2) -> $$1.b($$4).b((wz)$$2)).orElseGet(wz::i);
        }
        return xc.a($$02, this.f, $$13, $$22).map($$12 -> $$32.map(wz::b).reduce(($$1, $$2) -> $$1.b((wz)$$12).b((wz)$$2)).orElseGet(wz::i)).orElseGet(() -> wz.b($$32.collect(Collectors.joining(", "))));
    }

    @Override
    public xa.a<?> a() {
        return b;
    }
}

