/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class dhk
extends diu {
    public static final MapCodec<dhk> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)lt.e.r().fieldOf("concrete").forGetter($$0 -> $$0.b), dhk.u()).apply((Applicative)$$02, dhk::new));
    private final dfy b;

    public MapCodec<dhk> a() {
        return a;
    }

    public dhk(dfy $$0, dtb.d $$1) {
        super($$1);
        this.b = $$0;
    }

    @Override
    public void a(dcw $$0, jd $$1, dtc $$2, dtc $$3, cjg $$4) {
        if (dhk.a((dcc)$$0, $$1, $$3)) {
            $$0.a($$1, this.b.o(), 3);
        }
    }

    @Override
    public dtc a(cyd $$0) {
        dtc $$3;
        jd $$2;
        dcw $$1 = $$0.q();
        if (dhk.a((dcc)$$1, $$2 = $$0.a(), $$3 = $$1.a_($$2))) {
            return this.b.o();
        }
        return super.a($$0);
    }

    private static boolean a(dcc $$0, jd $$1, dtc $$2) {
        return dhk.n($$2) || dhk.a($$0, $$1);
    }

    private static boolean a(dcc $$0, jd $$1) {
        boolean $$2 = false;
        jd.a $$3 = $$1.k();
        for (ji $$4 : ji.values()) {
            dtc $$5 = $$0.a_($$3);
            if ($$4 == ji.a && !dhk.n($$5)) continue;
            $$3.a((kh)$$1, $$4);
            $$5 = $$0.a_($$3);
            if (!dhk.n($$5) || $$5.d($$0, $$1, $$4.g())) continue;
            $$2 = true;
            break;
        }
        return $$2;
    }

    private static boolean n(dtc $$0) {
        return $$0.u().a(awk.a);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if (dhk.a($$3, $$4)) {
            return this.b.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public int b(dtc $$0, dcc $$1, jd $$2) {
        return $$0.d((dcc)$$1, (jd)$$2).ak;
    }
}

