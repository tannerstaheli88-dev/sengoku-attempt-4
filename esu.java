/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;
import org.slf4j.Logger;

public class esu
extends ete {
    private static final Logger b = LogUtils.getLogger();
    public static final MapCodec<esu> a = RecordCodecBuilder.mapCodec($$02 -> esu.a($$02).and($$02.group((App)kb.a(lu.aL).optionalFieldOf("options").forGetter($$0 -> $$0.c), (App)Codec.BOOL.optionalFieldOf("only_compatible", (Object)true).forGetter($$0 -> $$0.d))).apply((Applicative)$$02, esu::new));
    private final Optional<jq<dac>> c;
    private final boolean d;

    esu(List<evc> $$0, Optional<jq<dac>> $$1, boolean $$2) {
        super($$0);
        this.c = $$1;
        this.d = $$2;
    }

    public etg<esu> b() {
        return eth.h;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        ayw $$22 = $$1.b();
        boolean $$3 = $$0.a(cut.qP);
        boolean $$4 = !$$3 && this.d;
        Stream<jm> $$5 = this.c.map(jq::a).orElseGet(() -> $$1.d().H_().d(lu.aL).i().map(Function.identity())).filter($$2 -> !$$4 || ((dac)$$2.a()).c($$0));
        List<jm> $$6 = $$5.toList();
        Optional<jm> $$7 = ad.b($$6, $$22);
        if ($$7.isEmpty()) {
            b.warn("Couldn't find a compatible enchantment for {}", (Object)$$0);
            return $$0;
        }
        return esu.a($$0, $$7.get(), $$22);
    }

    private static cuq a(cuq $$0, jm<dac> $$1, ayw $$2) {
        int $$3 = ayo.a($$2, $$1.a().d(), $$1.a().e());
        if ($$0.a(cut.qP)) {
            $$0 = new cuq(cut.uw);
        }
        $$0.a($$1, $$3);
        return $$0;
    }

    public static a c() {
        return new a();
    }

    public static a a(jo.a $$0) {
        return esu.c().a($$0.b(lu.aL).b(awh.n));
    }

    public static class a
    extends ete.a<a> {
        private Optional<jq<dac>> a = Optional.empty();
        private boolean b = true;

        protected a a() {
            return this;
        }

        public a a(jm<dac> $$0) {
            this.a = Optional.of(jq.a($$0));
            return this;
        }

        public a a(jq<dac> $$0) {
            this.a = Optional.of($$0);
            return this;
        }

        public a e() {
            this.b = false;
            return this;
        }

        @Override
        public etf b() {
            return new esu(this.g(), this.a, this.b);
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }
}

