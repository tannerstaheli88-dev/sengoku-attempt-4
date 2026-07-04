/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Function;

public class dxx
implements dyd {
    public static final MapCodec<dxx> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)kg.a.fieldOf("source_entity").forGetter(dxx::b), (App)Codec.FLOAT.fieldOf("y_offset").orElse((Object)Float.valueOf(0.0f)).forGetter($$0 -> Float.valueOf($$0.f))).apply((Applicative)$$02, ($$0, $$1) -> new dxx((Either<bsr, Either<UUID, Integer>>)Either.right((Object)Either.left((Object)$$0)), $$1.floatValue())));
    public static final yx<ByteBuf, dxx> b = yx.a(yv.g, dxx::c, yv.i, $$0 -> Float.valueOf($$0.f), ($$0, $$1) -> new dxx((Either<bsr, Either<UUID, Integer>>)Either.right((Object)Either.right((Object)$$0)), $$1.floatValue()));
    private Either<bsr, Either<UUID, Integer>> e;
    private final float f;

    public dxx(bsr $$0, float $$1) {
        this((Either<bsr, Either<UUID, Integer>>)Either.left((Object)$$0), $$1);
    }

    private dxx(Either<bsr, Either<UUID, Integer>> $$0, float $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    @Override
    public Optional<exc> a(dcw $$02) {
        if (this.e.left().isEmpty()) {
            this.b($$02);
        }
        return this.e.left().map($$0 -> $$0.dm().b(0.0, this.f, 0.0));
    }

    private void b(dcw $$02) {
        ((Optional)this.e.map(Optional::of, $$12 -> Optional.ofNullable((bsr)$$12.map($$1 -> {
            bsr bsr2;
            if ($$02 instanceof aqu) {
                aqu $$2 = (aqu)$$02;
                bsr2 = $$2.a((UUID)$$1);
            } else {
                bsr2 = null;
            }
            return bsr2;
        }, $$02::a)))).ifPresent($$0 -> {
            this.e = Either.left((Object)$$0);
        });
    }

    private UUID b() {
        return (UUID)this.e.map(bsr::cz, $$02 -> (UUID)$$02.map(Function.identity(), $$0 -> {
            throw new RuntimeException("Unable to get entityId from uuid");
        }));
    }

    private int c() {
        return (Integer)this.e.map(bsr::an, $$02 -> (Integer)$$02.map($$0 -> {
            throw new IllegalStateException("Unable to get entityId from uuid");
        }, Function.identity()));
    }

    public dye<dxx> a() {
        return dye.b;
    }

    public static class a
    implements dye<dxx> {
        @Override
        public MapCodec<dxx> a() {
            return a;
        }

        @Override
        public yx<ByteBuf, dxx> b() {
            return b;
        }
    }
}

