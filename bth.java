/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class bth
extends bsr
implements bso,
bum {
    private static final Logger b = LogUtils.getLogger();
    private static final ajw<Float> c = aka.a(bth.class, ajy.d);
    private static final ajw<Float> d = aka.a(bth.class, ajy.d);
    private static final ajw<Boolean> e = aka.a(bth.class, ajy.k);
    private static final String f = "width";
    private static final String g = "height";
    private static final String h = "attack";
    private static final String i = "interaction";
    private static final String j = "response";
    @Nullable
    private a k;
    @Nullable
    private a l;

    public bth(bsx<?> $$0, dcw $$1) {
        super($$0, $$1);
        this.ag = true;
    }

    @Override
    protected void a(aka.a $$0) {
        $$0.a(c, Float.valueOf(1.0f));
        $$0.a(d, Float.valueOf(1.0f));
        $$0.a(e, false);
    }

    @Override
    protected void a(ub $$02) {
        if ($$02.b(f, 99)) {
            this.a($$02.j(f));
        }
        if ($$02.b(g, 99)) {
            this.b($$02.j(g));
        }
        if ($$02.e(h)) {
            a.a.decode((DynamicOps)up.a, (Object)$$02.c(h)).resultOrPartial(ad.a("Interaction entity", arg_0 -> ((Logger)b).error(arg_0))).ifPresent($$0 -> {
                this.k = (a)$$0.getFirst();
            });
        } else {
            this.k = null;
        }
        if ($$02.e(i)) {
            a.a.decode((DynamicOps)up.a, (Object)$$02.c(i)).resultOrPartial(ad.a("Interaction entity", arg_0 -> ((Logger)b).error(arg_0))).ifPresent($$0 -> {
                this.l = (a)$$0.getFirst();
            });
        } else {
            this.l = null;
        }
        this.a($$02.q(j));
        this.a(this.au());
    }

    @Override
    protected void b(ub $$0) {
        $$0.a(f, this.s());
        $$0.a(g, this.t());
        if (this.k != null) {
            a.a.encodeStart((DynamicOps)up.a, (Object)this.k).ifSuccess($$1 -> $$0.a(h, (uy)$$1));
        }
        if (this.l != null) {
            a.a.encodeStart((DynamicOps)up.a, (Object)this.l).ifSuccess($$1 -> $$0.a(i, (uy)$$1));
        }
        $$0.a(j, this.v());
    }

    @Override
    public void a(ajw<?> $$0) {
        super.a($$0);
        if (d.equals($$0) || c.equals($$0)) {
            this.a(this.au());
        }
    }

    @Override
    public boolean bz() {
        return false;
    }

    @Override
    public boolean bA() {
        return true;
    }

    @Override
    public epj j_() {
        return epj.d;
    }

    @Override
    public boolean r_() {
        return true;
    }

    @Override
    public boolean u(bsr $$0) {
        if ($$0 instanceof cmx) {
            cmx $$1 = (cmx)$$0;
            this.k = new a($$1.cz(), this.dO().Z());
            if ($$1 instanceof aqv) {
                aqv $$2 = (aqv)$$1;
                an.h.a($$2, this, $$1.dP().o(), 1.0f, 1.0f, false);
            }
            return !this.v();
        }
        return false;
    }

    @Override
    public bqr a(cmx $$0, bqq $$1) {
        if (this.dO().B) {
            return this.v() ? bqr.a : bqr.c;
        }
        this.l = new a($$0.cz(), this.dO().Z());
        return bqr.c;
    }

    @Override
    public void l() {
    }

    @Override
    @Nullable
    public btn Y_() {
        if (this.k != null) {
            return this.dO().b(this.k.a());
        }
        return null;
    }

    @Override
    @Nullable
    public btn p() {
        if (this.l != null) {
            return this.dO().b(this.l.a());
        }
        return null;
    }

    private void a(float $$0) {
        this.ao.a(c, Float.valueOf($$0));
    }

    private float s() {
        return this.ao.a(c).floatValue();
    }

    private void b(float $$0) {
        this.ao.a(d, Float.valueOf($$0));
    }

    private float t() {
        return this.ao.a(d).floatValue();
    }

    private void a(boolean $$0) {
        this.ao.a(e, $$0);
    }

    private boolean v() {
        return this.ao.a(e);
    }

    private bsu w() {
        return bsu.b(this.s(), this.t());
    }

    @Override
    public bsu a(bua $$0) {
        return this.w();
    }

    @Override
    protected ewx au() {
        return this.w().a(this.dm());
    }

    static final class a
    extends Record {
        private final UUID b;
        private final long c;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)kg.a.fieldOf("player").forGetter(a::a), (App)Codec.LONG.fieldOf("timestamp").forGetter(a::b)).apply((Applicative)$$0, a::new));

        a(UUID $$0, long $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;timestamp", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;timestamp", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;timestamp", "b", "c"}, this, $$0);
        }

        public UUID a() {
            return this.b;
        }

        public long b() {
            return this.c;
        }
    }
}

