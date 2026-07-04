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
import java.util.stream.Stream;
import javax.annotation.Nullable;

public final class ya
extends Record
implements yb {
    private final String d;
    @Nullable
    private final gr e;
    public static final MapCodec<ya> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.STRING.fieldOf("block").forGetter(ya::b)).apply((Applicative)$$0, ya::new));
    public static final yb.a<ya> b = new yb.a<ya>(a, "block");

    public ya(String $$0) {
        this($$0, ya.a($$0));
    }

    public ya(String $$0, @Nullable gr $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    @Nullable
    private static gr a(String $$0) {
        try {
            return gp.a().a(new StringReader($$0));
        }
        catch (CommandSyntaxException $$1) {
            return null;
        }
    }

    @Override
    public Stream<ub> a(et $$0) {
        dqh $$3;
        jd $$2;
        aqu $$1;
        if (this.e != null && ($$1 = $$0.e()).p($$2 = this.e.c($$0)) && ($$3 = $$1.c_($$2)) != null) {
            return Stream.of($$3.b($$0.v()));
        }
        return Stream.empty();
    }

    @Override
    public yb.a<?> a() {
        return b;
    }

    @Override
    public String toString() {
        return "block=" + this.d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof ya)) return false;
        ya $$1 = (ya)$$0;
        if (!this.d.equals($$1.d)) return false;
        return true;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode();
    }

    public String b() {
        return this.d;
    }

    @Nullable
    public gr c() {
        return this.e;
    }
}

