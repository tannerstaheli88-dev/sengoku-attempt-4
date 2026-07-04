/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;

public class yh
implements xa {
    public static final MapCodec<yh> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.STRING.fieldOf("name").forGetter(yh::b), (App)Codec.STRING.fieldOf("objective").forGetter(yh::d)).apply((Applicative)$$0, yh::new));
    public static final MapCodec<yh> b = a.fieldOf("score");
    public static final xa.a<yh> c = new xa.a<yh>(b, "score");
    private final String d;
    @Nullable
    private final hi e;
    private final String f;

    @Nullable
    private static hi a(String $$0) {
        try {
            return new hj(new StringReader($$0), true).t();
        }
        catch (CommandSyntaxException commandSyntaxException) {
            return null;
        }
    }

    public yh(String $$0, String $$1) {
        this.d = $$0;
        this.e = yh.a($$0);
        this.f = $$1;
    }

    @Override
    public xa.a<?> a() {
        return c;
    }

    public String b() {
        return this.d;
    }

    @Nullable
    public hi c() {
        return this.e;
    }

    public String d() {
        return this.f;
    }

    private eyf a(et $$0) throws CommandSyntaxException {
        List<? extends bsr> $$1;
        if (this.e != null && !($$1 = this.e.b($$0)).isEmpty()) {
            if ($$1.size() != 1) {
                throw fg.a.create();
            }
            return $$1.get(0);
        }
        return eyf.c(this.d);
    }

    private xn a(eyf $$0, et $$1) {
        eyc $$5;
        alk $$3;
        exy $$4;
        MinecraftServer $$2 = $$1.l();
        if ($$2 != null && ($$4 = ($$3 = $$2.aK()).a(this.f)) != null && ($$5 = $$3.d($$0, $$4)) != null) {
            return $$5.a($$4.a(ys.b));
        }
        return wz.i();
    }

    @Override
    public xn a(@Nullable et $$0, @Nullable bsr $$1, int $$2) throws CommandSyntaxException {
        if ($$0 == null) {
            return wz.i();
        }
        eyf $$3 = this.a($$0);
        eyf $$4 = $$1 != null && $$3.equals(eyf.cC) ? $$1 : $$3;
        return this.a($$4, $$0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof yh)) return false;
        yh $$1 = (yh)$$0;
        if (!this.d.equals($$1.d)) return false;
        if (!this.f.equals($$1.f)) return false;
        return true;
    }

    public int hashCode() {
        int $$0 = this.d.hashCode();
        $$0 = 31 * $$0 + this.f.hashCode();
        return $$0;
    }

    public String toString() {
        return "score{name='" + this.d + "', objective='" + this.f + "'}";
    }
}

