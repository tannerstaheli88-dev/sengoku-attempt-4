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
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public class esk
extends esj {
    public static final MapCodec<esk> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.either(akq.a(lu.bc), erw.d).fieldOf("value").forGetter($$0 -> $$0.j)).and(esk.b($$02)).apply((Applicative)$$02, esk::new));
    private final Either<akq<erw>, erw> j;

    private esk(Either<akq<erw>, erw> $$0, int $$1, int $$2, List<evc> $$3, List<etf> $$4) {
        super($$1, $$2, $$3, $$4);
        this.j = $$0;
    }

    @Override
    public esi a() {
        return esf.d;
    }

    @Override
    public void a(Consumer<cuq> $$02, err $$12) {
        ((erw)this.j.map($$1 -> $$12.a().a(lu.bc, $$1).map(jm::a).orElse(erw.a), $$0 -> $$0)).a($$12, $$02);
    }

    @Override
    public void a(erx $$0) {
        Optional $$12 = this.j.left();
        if ($$12.isPresent()) {
            akq $$2 = (akq)$$12.get();
            if (!$$0.b()) {
                $$0.b("Uses reference to " + String.valueOf($$2.a()) + ", but references are not allowed");
                return;
            }
            if ($$0.a($$2)) {
                $$0.b("Table " + String.valueOf($$2.a()) + " is recursively called");
                return;
            }
        }
        super.a($$0);
        this.j.ifLeft($$1 -> $$0.a().a(lu.bc, $$1).ifPresentOrElse($$2 -> ((erw)$$2.a()).a($$0.a("->{" + String.valueOf($$1.a()) + "}", (akq<?>)$$1)), () -> $$0.b("Unknown loot table called " + String.valueOf($$1.a())))).ifRight($$1 -> $$1.a($$0.a("->{inline}")));
    }

    public static esj.a<?> a(akq<erw> $$0) {
        return esk.a((int $$1, int $$2, List<evc> $$3, List<etf> $$4) -> new esk((Either<akq<erw>, erw>)Either.left((Object)$$0), $$1, $$2, $$3, $$4));
    }

    public static esj.a<?> a(erw $$0) {
        return esk.a((int $$1, int $$2, List<evc> $$3, List<etf> $$4) -> new esk((Either<akq<erw>, erw>)Either.right((Object)$$0), $$1, $$2, $$3, $$4));
    }
}

