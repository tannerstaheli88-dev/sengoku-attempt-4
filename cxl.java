/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.ints.IntList
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public final class cxl
extends Record
implements cxy {
    private final a e;
    private final IntList f;
    private final IntList g;
    private final boolean h;
    private final boolean i;
    public static final cxl a = new cxl(cxl$a.a, IntList.of(), IntList.of(), false, false);
    public static final Codec<IntList> b = Codec.INT.listOf().xmap(IntArrayList::new, ArrayList::new);
    public static final Codec<cxl> c = RecordCodecBuilder.create($$0 -> $$0.group((App)cxl$a.g.fieldOf("shape").forGetter(cxl::a), (App)b.optionalFieldOf("colors", (Object)IntList.of()).forGetter(cxl::b), (App)b.optionalFieldOf("fade_colors", (Object)IntList.of()).forGetter(cxl::c), (App)Codec.BOOL.optionalFieldOf("has_trail", (Object)false).forGetter(cxl::d), (App)Codec.BOOL.optionalFieldOf("has_twinkle", (Object)false).forGetter(cxl::e)).apply((Applicative)$$0, cxl::new));
    private static final yx<ByteBuf, IntList> j = yv.f.a(yv.a()).a(IntArrayList::new, ArrayList::new);
    public static final yx<ByteBuf, cxl> d = yx.a(cxl$a.f, cxl::a, j, cxl::b, j, cxl::c, yv.b, cxl::d, yv.b, cxl::e, cxl::new);
    private static final wz k = wz.c("item.minecraft.firework_star.custom_color");

    public cxl(a $$0, IntList $$1, IntList $$2, boolean $$3, boolean $$4) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
        this.h = $$3;
        this.i = $$4;
    }

    @Override
    public void a(cul.b $$0, Consumer<wz> $$1, cwm $$2) {
        this.a($$1);
        this.b($$1);
    }

    public void a(Consumer<wz> $$0) {
        $$0.accept(this.e.a().a(n.h));
    }

    public void b(Consumer<wz> $$0) {
        if (!this.f.isEmpty()) {
            $$0.accept(cxl.a(wz.i().a(n.h), this.f));
        }
        if (!this.g.isEmpty()) {
            $$0.accept(cxl.a(wz.c("item.minecraft.firework_star.fade_to").b(wy.v).a(n.h), this.g));
        }
        if (this.h) {
            $$0.accept(wz.c("item.minecraft.firework_star.trail").a(n.h));
        }
        if (this.i) {
            $$0.accept(wz.c("item.minecraft.firework_star.flicker").a(n.h));
        }
    }

    private static wz a(xn $$0, IntList $$1) {
        for (int $$2 = 0; $$2 < $$1.size(); ++$$2) {
            if ($$2 > 0) {
                $$0.f(", ");
            }
            $$0.b(cxl.a($$1.getInt($$2)));
        }
        return $$0;
    }

    private static wz a(int $$0) {
        cti $$1 = cti.b($$0);
        if ($$1 == null) {
            return k;
        }
        return wz.c("item.minecraft.firework_star." + $$1.b());
    }

    public cxl a(IntList $$0) {
        return new cxl(this.e, this.f, (IntList)new IntArrayList($$0), this.h, this.i);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxl.class, "shape;colors;fadeColors;hasTrail;hasTwinkle", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxl.class, "shape;colors;fadeColors;hasTrail;hasTwinkle", "e", "f", "g", "h", "i"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxl.class, "shape;colors;fadeColors;hasTrail;hasTwinkle", "e", "f", "g", "h", "i"}, this, $$0);
    }

    public a a() {
        return this.e;
    }

    public IntList b() {
        return this.f;
    }

    public IntList c() {
        return this.g;
    }

    public boolean d() {
        return this.h;
    }

    public boolean e() {
        return this.i;
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a(0, "small_ball");
        public static final /* enum */ a b = new a(1, "large_ball");
        public static final /* enum */ a c = new a(2, "star");
        public static final /* enum */ a d = new a(3, "creeper");
        public static final /* enum */ a e = new a(4, "burst");
        private static final IntFunction<a> h;
        public static final yx<ByteBuf, a> f;
        public static final Codec<a> g;
        private final int i;
        private final String j;
        private static final /* synthetic */ a[] k;

        public static a[] values() {
            return (a[])k.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(int $$0, String $$1) {
            this.i = $$0;
            this.j = $$1;
        }

        public xn a() {
            return wz.c("item.minecraft.firework_star.shape." + this.j);
        }

        public int b() {
            return this.i;
        }

        public static a a(int $$0) {
            return h.apply($$0);
        }

        @Override
        public String c() {
            return this.j;
        }

        private static /* synthetic */ a[] d() {
            return new a[]{a, b, c, d, e};
        }

        static {
            k = cxl$a.d();
            h = axe.a(a::b, cxl$a.values(), axe.a.a);
            f = yv.a(h, a::b);
            g = azk.b(a::values);
        }
    }
}

