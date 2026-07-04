/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;

public final class cxn
extends Record {
    private final List<b> e;
    private final boolean f;
    public static final cxn a = new cxn(List.of(), true);
    private static final Codec<cxn> g = RecordCodecBuilder.create($$0 -> $$0.group((App)cxn$b.a.listOf().fieldOf("modifiers").forGetter(cxn::b), (App)Codec.BOOL.optionalFieldOf("show_in_tooltip", (Object)true).forGetter(cxn::c)).apply((Applicative)$$0, cxn::new));
    public static final Codec<cxn> b = Codec.withAlternative(g, (Codec)cxn$b.a.listOf(), $$0 -> new cxn((List<b>)$$0, true));
    public static final yx<wk, cxn> c = yx.a(cxn$b.b.a(yv.a()), cxn::b, yv.b, cxn::c, cxn::new);
    public static final DecimalFormat d = ad.a(new DecimalFormat("#.##"), $$0 -> $$0.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.ROOT)));

    public cxn(List<b> $$0, boolean $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    public cxn a(boolean $$0) {
        return new cxn(this.e, $$0);
    }

    public static a a() {
        return new a();
    }

    public cxn a(jm<bur> $$0, buu $$1, bsz $$2) {
        ImmutableList.Builder $$3 = ImmutableList.builderWithExpectedSize((int)(this.e.size() + 1));
        for (b $$4 : this.e) {
            if ($$4.a($$0, $$1.b())) continue;
            $$3.add((Object)$$4);
        }
        $$3.add((Object)new b($$0, $$1, $$2));
        return new cxn((List<b>)$$3.build(), this.f);
    }

    public void a(bsz $$0, BiConsumer<jm<bur>, buu> $$1) {
        for (b $$2 : this.e) {
            if (!$$2.e.equals($$0)) continue;
            $$1.accept($$2.c, $$2.d);
        }
    }

    public void a(bsy $$0, BiConsumer<jm<bur>, buu> $$1) {
        for (b $$2 : this.e) {
            if (!$$2.e.b($$0)) continue;
            $$1.accept($$2.c, $$2.d);
        }
    }

    public double a(double $$0, bsy $$1) {
        double $$2 = $$0;
        for (b $$3 : this.e) {
            if (!$$3.e.b($$1)) continue;
            double $$4 = $$3.d.c();
            $$2 += (switch ($$3.d.d()) {
                default -> throw new MatchException(null, null);
                case buu.a.a -> $$4;
                case buu.a.b -> $$4 * $$0;
                case buu.a.c -> $$4 * $$2;
            });
        }
        return $$2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxn.class, "modifiers;showInTooltip", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxn.class, "modifiers;showInTooltip", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxn.class, "modifiers;showInTooltip", "e", "f"}, this, $$0);
    }

    public List<b> b() {
        return this.e;
    }

    public boolean c() {
        return this.f;
    }

    public static class a {
        private final ImmutableList.Builder<b> a = ImmutableList.builder();

        a() {
        }

        public a a(jm<bur> $$0, buu $$1, bsz $$2) {
            this.a.add((Object)new b($$0, $$1, $$2));
            return this;
        }

        public cxn a() {
            return new cxn((List<b>)this.a.build(), true);
        }
    }

    public static final class b
    extends Record {
        final jm<bur> c;
        final buu d;
        final bsz e;
        public static final Codec<b> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bur.a.fieldOf("type").forGetter(b::a), (App)buu.a.forGetter(b::b), (App)bsz.l.optionalFieldOf("slot", (Object)bsz.a).forGetter(b::c)).apply((Applicative)$$0, b::new));
        public static final yx<wk, b> b = yx.a(bur.b, b::a, buu.c, b::b, bsz.m, b::c, b::new);

        public b(jm<bur> $$0, buu $$1, bsz $$2) {
            this.c = $$0;
            this.d = $$1;
            this.e = $$2;
        }

        public boolean a(jm<bur> $$0, akr $$1) {
            return $$0.equals(this.c) && this.d.a($$1);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "attribute;modifier;slot", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "attribute;modifier;slot", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "attribute;modifier;slot", "c", "d", "e"}, this, $$0);
        }

        public jm<bur> a() {
            return this.c;
        }

        public buu b() {
            return this.d;
        }

        public bsz c() {
            return this.e;
        }
    }
}

