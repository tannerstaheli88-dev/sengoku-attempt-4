/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.function.Supplier;

public class djx
extends dfy {
    public static final MapCodec<djx> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)lt.e.r().fieldOf("host").forGetter(djx::b), djx.u()).apply((Applicative)$$0, djx::new));
    private final dfy b;
    private static final Map<dfy, dfy> c = Maps.newIdentityHashMap();
    private static final Map<dtc, dtc> d = Maps.newIdentityHashMap();
    private static final Map<dtc, dtc> e = Maps.newIdentityHashMap();

    public MapCodec<? extends djx> a() {
        return a;
    }

    public djx(dfy $$0, dtb.d $$1) {
        super($$1.e($$0.x() / 2.0f).f(0.75f));
        this.b = $$0;
        c.put($$0, this);
    }

    public dfy b() {
        return this.b;
    }

    public static boolean m(dtc $$0) {
        return c.containsKey($$0.b());
    }

    private void a(aqu $$0, jd $$1) {
        ckk $$2 = bsx.aM.a($$0);
        if ($$2 != null) {
            $$2.b((double)$$1.u() + 0.5, $$1.v(), (double)$$1.w() + 0.5, 0.0f, 0.0f);
            $$0.b($$2);
            $$2.T();
        }
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, cuq $$3, boolean $$4) {
        super.a($$0, $$1, $$2, $$3, $$4);
        if ($$1.ab().b(dcs.h) && !dae.a($$3, awh.t)) {
            this.a($$1, $$2);
        }
    }

    public static dtc n(dtc $$0) {
        return djx.a(d, $$0, () -> c.get($$0.b()).o());
    }

    public dtc o(dtc $$0) {
        return djx.a(e, $$0, () -> this.b().o());
    }

    private static dtc a(Map<dtc, dtc> $$0, dtc $$12, Supplier<dtc> $$2) {
        return $$0.computeIfAbsent($$12, $$1 -> {
            dtc $$2 = (dtc)$$2.get();
            for (duf<?> $$3 : $$1.B()) {
                $$2 = $$2.b($$3) ? (dtc)$$2.a($$3, $$1.c($$3)) : $$2;
            }
            return $$2;
        });
    }
}

