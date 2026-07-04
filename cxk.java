/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

public final class cxk
extends Record
implements cxy {
    private final int d;
    private final boolean e;
    private static final Codec<cxk> f = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.INT.fieldOf("rgb").forGetter(cxk::a), (App)Codec.BOOL.optionalFieldOf("show_in_tooltip", (Object)true).forGetter(cxk::b)).apply((Applicative)$$0, cxk::new));
    public static final Codec<cxk> a = Codec.withAlternative(f, (Codec)Codec.INT, $$0 -> new cxk((int)$$0, true));
    public static final yx<ByteBuf, cxk> b = yx.a(yv.f, cxk::a, yv.b, cxk::b, cxk::new);
    public static final int c = -6265536;

    public cxk(int $$0, boolean $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    public static int a(cuq $$0, int $$1) {
        cxk $$2 = $$0.a(kq.z);
        return $$2 != null ? axy.b.e($$2.a()) : $$1;
    }

    public static cuq a(cuq $$0, List<ctj> $$1) {
        if (!$$0.a(awn.bx)) {
            return cuq.l;
        }
        cuq $$2 = $$0.c(1);
        int $$3 = 0;
        int $$4 = 0;
        int $$5 = 0;
        int $$6 = 0;
        int $$7 = 0;
        cxk $$8 = $$2.a(kq.z);
        if ($$8 != null) {
            int $$9 = axy.b.b($$8.a());
            int $$10 = axy.b.c($$8.a());
            int $$11 = axy.b.d($$8.a());
            $$6 += Math.max($$9, Math.max($$10, $$11));
            $$3 += $$9;
            $$4 += $$10;
            $$5 += $$11;
            ++$$7;
        }
        for (ctj $$12 : $$1) {
            int $$13 = $$12.c().d();
            int $$14 = axy.b.b($$13);
            int $$15 = axy.b.c($$13);
            int $$16 = axy.b.d($$13);
            $$6 += Math.max($$14, Math.max($$15, $$16));
            $$3 += $$14;
            $$4 += $$15;
            $$5 += $$16;
            ++$$7;
        }
        int $$17 = $$3 / $$7;
        int $$18 = $$4 / $$7;
        int $$19 = $$5 / $$7;
        float $$20 = (float)$$6 / (float)$$7;
        float $$21 = Math.max($$17, Math.max($$18, $$19));
        $$17 = (int)((float)$$17 * $$20 / $$21);
        $$18 = (int)((float)$$18 * $$20 / $$21);
        $$19 = (int)((float)$$19 * $$20 / $$21);
        int $$22 = axy.b.a(0, $$17, $$18, $$19);
        boolean $$23 = $$8 == null || $$8.b();
        $$2.b(kq.z, new cxk($$22, $$23));
        return $$2;
    }

    @Override
    public void a(cul.b $$0, Consumer<wz> $$1, cwm $$2) {
        if (!this.e) {
            return;
        }
        if ($$2.a()) {
            $$1.accept(wz.a("item.color", new Object[]{String.format(Locale.ROOT, "#%06X", this.d)}).a(n.h));
        } else {
            $$1.accept(wz.c("item.dyed").a(n.h, n.u));
        }
    }

    public cxk a(boolean $$0) {
        return new cxk(this.d, $$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxk.class, "rgb;showInTooltip", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxk.class, "rgb;showInTooltip", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxk.class, "rgb;showInTooltip", "d", "e"}, this, $$0);
    }

    public int a() {
        return this.d;
    }

    public boolean b() {
        return this.e;
    }
}

