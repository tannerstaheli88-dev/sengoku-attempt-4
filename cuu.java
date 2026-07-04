/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Consumer;

public final class cuu
extends Record
implements cxy {
    private final ctl<cuv> c;
    private final boolean d;
    public static final Codec<cuu> a = RecordCodecBuilder.create($$0 -> $$0.group((App)ctl.a(lu.L, cuv.c).fieldOf("song").forGetter(cuu::a), (App)Codec.BOOL.optionalFieldOf("show_in_tooltip", (Object)true).forGetter(cuu::b)).apply((Applicative)$$0, cuu::new));
    public static final yx<wk, cuu> b = yx.a(ctl.a(lu.L, cuv.d), cuu::a, yv.b, cuu::b, cuu::new);

    public cuu(ctl<cuv> $$0, boolean $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    public void a(cul.b $$0, Consumer<wz> $$12, cwm $$2) {
        jo.a $$3 = $$0.a();
        if (this.d && $$3 != null) {
            this.c.a($$3).ifPresent($$1 -> {
                xn $$2 = ((cuv)$$1.a()).c().f();
                xc.a($$2, xw.a.a(n.h));
                $$12.accept($$2);
            });
        }
    }

    public cuu a(boolean $$0) {
        return new cuu(this.c, $$0);
    }

    public static bqt a(dcw $$0, jd $$1, cuq $$2, cmx $$3) {
        cuu $$4 = $$2.a(kq.R);
        if ($$4 == null) {
            return bqt.d;
        }
        dtc $$5 = $$0.a_($$1);
        if (!$$5.a(dga.dT) || $$5.c(dkb.b).booleanValue()) {
            return bqt.d;
        }
        if (!$$0.B) {
            cuq $$6 = $$2.b(1, (btn)$$3);
            dqh dqh2 = $$0.c_($$1);
            if (dqh2 instanceof drj) {
                drj $$7 = (drj)dqh2;
                $$7.b($$6);
                $$0.a(dxz.c, $$1, dxz.a.a($$3, $$5));
            }
            $$3.a(avz.al);
        }
        return bqt.a($$0.B);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cuu.class, "song;showInTooltip", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cuu.class, "song;showInTooltip", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cuu.class, "song;showInTooltip", "c", "d"}, this, $$0);
    }

    public ctl<cuv> a() {
        return this.c;
    }

    public boolean b() {
        return this.d;
    }
}

