/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Set;

public class esx
extends ete {
    public static final awu<ejr> a = awq.l;
    public static final jm<eqo> b = eqp.i;
    public static final byte c = 2;
    public static final int d = 50;
    public static final boolean e = true;
    public static final MapCodec<esx> f = RecordCodecBuilder.mapCodec($$02 -> esx.a($$02).and($$02.group((App)awu.a(lu.aR).optionalFieldOf("destination", a).forGetter($$0 -> $$0.h), (App)eqo.b.optionalFieldOf("decoration", b).forGetter($$0 -> $$0.i), (App)Codec.BYTE.optionalFieldOf("zoom", (Object)2).forGetter($$0 -> $$0.j), (App)Codec.INT.optionalFieldOf("search_radius", (Object)50).forGetter($$0 -> $$0.k), (App)Codec.BOOL.optionalFieldOf("skip_existing_chunks", (Object)true).forGetter($$0 -> $$0.l))).apply((Applicative)$$02, esx::new));
    private final awu<ejr> h;
    private final jm<eqo> i;
    private final byte j;
    private final int k;
    private final boolean l;

    esx(List<evc> $$0, awu<ejr> $$1, jm<eqo> $$2, byte $$3, int $$4, boolean $$5) {
        super($$0);
        this.h = $$1;
        this.i = $$2;
        this.j = $$3;
        this.k = $$4;
        this.l = $$5;
    }

    public etg<esx> b() {
        return eth.q;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(eun.f);
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        aqu $$3;
        jd $$4;
        if (!$$0.a(cut.uj)) {
            return $$0;
        }
        exc $$2 = $$1.c(eun.f);
        if ($$2 != null && ($$4 = ($$3 = $$1.d()).a(this.h, jd.a($$2), this.k, this.l)) != null) {
            cuq $$5 = cvc.a($$3, $$4.u(), $$4.w(), this.j, true, true);
            cvc.a($$3, $$5);
            eqt.a($$5, $$4, "+", this.i);
            return $$5;
        }
        return $$0;
    }

    public static a c() {
        return new a();
    }

    public static class a
    extends ete.a<a> {
        private awu<ejr> a = a;
        private jm<eqo> b = b;
        private byte c = (byte)2;
        private int d = 50;
        private boolean e = true;

        protected a a() {
            return this;
        }

        public a a(awu<ejr> $$0) {
            this.a = $$0;
            return this;
        }

        public a a(jm<eqo> $$0) {
            this.b = $$0;
            return this;
        }

        public a a(byte $$0) {
            this.c = $$0;
            return this;
        }

        public a a(int $$0) {
            this.d = $$0;
            return this;
        }

        public a a(boolean $$0) {
            this.e = $$0;
            return this;
        }

        @Override
        public etf b() {
            return new esx(this.g(), this.a, this.b, this.c, this.d, this.e);
        }

        @Override
        protected /* synthetic */ ete.a c() {
            return this.a();
        }
    }
}

