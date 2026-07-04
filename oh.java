/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
import com.google.gson.JsonElement;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class oh {
    public static final a a = oh.a(of::a, oe.c);
    public static final a b = oh.a(of::a, oe.d);
    public static final a c = oh.a(of::a, oe.e);
    public static final a d = oh.a(of::k, oe.j);
    public static final a e = oh.a(of::k, oe.k);
    public static final a f = oh.a(of::q, oe.n);
    public static final a g = oh.a(of::l, oe.m);
    public static final a h = oh.a(of::B, oe.p);
    public static final a i = oh.a(of::A, oe.q);
    public static final a j = oh.a(of::f, oe.aw);
    public static final a k = oh.a(of::g, oe.ax);
    public static final a l = oh.a(of::g, oe.ay);
    public static final a m = oh.a(of::g, oe.az);
    public static final a n = oh.a(of::g, oe.aA);
    public static final a o = oh.a(of::i, oe.aD);
    public static final a p = oh.a(of::j, oe.aB);
    public static final a q = oh.a(of::u, oe.aa);
    public static final a r = oh.a(of::D, oe.aS);
    public static final a s = oh.a(of::a, oe.ad);
    public static final a t = oh.a(of::x, oe.bd);
    public static final a u = oh.a(of::x, oe.be);
    public static final a v = oh.a(of::b, oe.bk);
    public static final a w = oh.a(of::n, oe.j);
    public static final a x = oh.a(of::n, oe.k);
    public static final a y = oh.a(of::r, oe.n);
    public static final a z = oh.a(of::s, oe.j);
    private final of A;
    private final od B;

    private oh(of $$0, od $$1) {
        this.A = $$0;
        this.B = $$1;
    }

    public od a() {
        return this.B;
    }

    public of b() {
        return this.A;
    }

    public oh a(Consumer<of> $$0) {
        $$0.accept(this.A);
        return this;
    }

    public akr a(dfy $$0, BiConsumer<akr, Supplier<JsonElement>> $$1) {
        return this.B.a($$0, this.A, $$1);
    }

    public akr a(dfy $$0, String $$1, BiConsumer<akr, Supplier<JsonElement>> $$2) {
        return this.B.a($$0, $$1, this.A, $$2);
    }

    private static a a(Function<dfy, of> $$0, od $$1) {
        return $$2 -> new oh((of)$$0.apply($$2), $$1);
    }

    public static oh a(akr $$0) {
        return new oh(of.b($$0), oe.c);
    }

    @FunctionalInterface
    public static interface a {
        public oh get(dfy var1);

        default public akr create(dfy $$0, BiConsumer<akr, Supplier<JsonElement>> $$1) {
            return this.get($$0).a($$0, $$1);
        }

        default public akr createWithSuffix(dfy $$0, String $$1, BiConsumer<akr, Supplier<JsonElement>> $$2) {
            return this.get($$0).a($$0, $$1, $$2);
        }

        default public a updateTexture(Consumer<of> $$0) {
            return $$1 -> this.get($$1).a($$0);
        }
    }
}

