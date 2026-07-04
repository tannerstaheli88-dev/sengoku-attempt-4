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
import java.util.stream.Stream;
import javax.annotation.Nullable;

public final class yc
extends Record
implements yb {
    private final String d;
    @Nullable
    private final hi e;
    public static final MapCodec<yc> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)Codec.STRING.fieldOf("entity").forGetter(yc::b)).apply((Applicative)$$0, yc::new));
    public static final yb.a<yc> b = new yb.a<yc>(a, "entity");

    public yc(String $$0) {
        this($$0, yc.a($$0));
    }

    public yc(String $$0, @Nullable hi $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    @Nullable
    private static hi a(String $$0) {
        try {
            hj $$1 = new hj(new StringReader($$0), true);
            return $$1.t();
        }
        catch (CommandSyntaxException $$2) {
            return null;
        }
    }

    @Override
    public Stream<ub> a(et $$0) throws CommandSyntaxException {
        if (this.e != null) {
            List<? extends bsr> $$1 = this.e.b($$0);
            return $$1.stream().map(dk::b);
        }
        return Stream.empty();
    }

    @Override
    public yb.a<?> a() {
        return b;
    }

    @Override
    public String toString() {
        return "entity=" + this.d;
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
        if (!($$0 instanceof yc)) return false;
        yc $$1 = (yc)$$0;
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
    public hi c() {
        return this.e;
    }
}

