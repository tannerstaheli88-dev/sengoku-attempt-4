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
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public class elw
extends ejr {
    public static final MapCodec<elw> d = RecordCodecBuilder.mapCodec($$02 -> $$02.group(elw.a($$02), (App)elw$a.c.fieldOf("mineshaft_type").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, elw::new));
    private final a e;

    public elw(ejr.c $$0, a $$1) {
        super($$0);
        this.e = $$1;
    }

    @Override
    public Optional<ejr.b> a(ejr.a $$0) {
        $$0.f().j();
        dcd $$1 = $$0.h();
        jd $$2 = new jd($$1.b(), 50, $$1.e());
        ekj $$3 = new ekj();
        int $$4 = this.a($$3, $$0);
        return Optional.of(new ejr.b($$2.b(0, $$4, 0), (Either<Consumer<ekj>, ekj>)Either.right((Object)$$3)));
    }

    private int a(ekj $$0, ejr.a $$1) {
        dcd $$2 = $$1.h();
        dzx $$3 = $$1.f();
        duz $$4 = $$1.b();
        elv.d $$5 = new elv.d(0, $$3, $$2.a(2), $$2.b(2), this.e);
        $$0.a($$5);
        $$5.a($$5, $$0, $$3);
        int $$6 = $$4.f();
        if (this.e == elw$a.b) {
            jd $$7 = $$0.d().g();
            int $$8 = $$4.a($$7.u(), $$7.w(), dyy.a.a, $$1.i(), $$1.d());
            int $$9 = $$8 <= $$6 ? $$6 : ayo.b((ayw)$$3, $$6, $$8);
            int $$10 = $$9 - $$7.v();
            $$0.a($$10);
            return $$10;
        }
        return $$0.a($$6, $$4.g(), $$3, 10);
    }

    @Override
    public eka<?> e() {
        return eka.h;
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("normal", dga.U, dga.n, dga.dU);
        public static final /* enum */ a b = new a("mesa", dga.aa, dga.t, dga.ki);
        public static final Codec<a> c;
        private static final IntFunction<a> d;
        private final String e;
        private final dtc f;
        private final dtc g;
        private final dtc h;
        private static final /* synthetic */ a[] i;

        public static a[] values() {
            return (a[])i.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0, dfy $$1, dfy $$2, dfy $$3) {
            this.e = $$0;
            this.f = $$1.o();
            this.g = $$2.o();
            this.h = $$3.o();
        }

        public String a() {
            return this.e;
        }

        public static a a(int $$0) {
            return d.apply($$0);
        }

        public dtc b() {
            return this.f;
        }

        public dtc d() {
            return this.g;
        }

        public dtc e() {
            return this.h;
        }

        @Override
        public String c() {
            return this.e;
        }

        private static /* synthetic */ a[] f() {
            return new a[]{a, b};
        }

        static {
            i = elw$a.f();
            c = azk.a(a::values);
            d = axe.a(Enum::ordinal, elw$a.values(), axe.a.a);
        }
    }
}

