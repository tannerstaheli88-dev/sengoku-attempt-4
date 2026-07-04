/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.util.Optional;

public class dxv
implements dyd {
    public static final MapCodec<dxv> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)jd.a.fieldOf("pos").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, dxv::new));
    public static final yx<ByteBuf, dxv> b = yx.a(jd.b, $$0 -> $$0.e, dxv::new);
    private final jd e;

    public dxv(jd $$0) {
        this.e = $$0;
    }

    @Override
    public Optional<exc> a(dcw $$0) {
        return Optional.of(exc.b(this.e));
    }

    public dye<dxv> a() {
        return dye.a;
    }

    public static class a
    implements dye<dxv> {
        @Override
        public MapCodec<dxv> a() {
            return a;
        }

        @Override
        public yx<ByteBuf, dxv> b() {
            return b;
        }
    }
}

