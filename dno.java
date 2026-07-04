/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;
import java.util.function.Consumer;

public class dno
extends dfy {
    public static final MapCodec<dno> a = dno.b(dno::new);
    public static final int b = 6;
    public static final int c = 64;
    private static final ji[] d = ji.values();

    public MapCodec<dno> a() {
        return a;
    }

    protected dno(dtb.d $$0) {
        super($$0);
    }

    @Override
    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$3.a($$0.b())) {
            return;
        }
        this.a($$1, $$2);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3, jd $$4, boolean $$5) {
        this.a($$1, $$2);
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    protected void a(dcw $$0, jd $$1) {
        if (this.b($$0, $$1)) {
            $$0.a($$1, dga.aP.o(), 2);
            $$0.a(null, $$1, avp.yW, avq.e, 1.0f, 1.0f);
        }
    }

    private boolean b(dcw $$02, jd $$12) {
        return jd.a($$12, 6, 65, (jd $$0, Consumer<jd> $$1) -> {
            for (ji $$2 : d) {
                $$1.accept($$0.a($$2));
            }
        }, (jd $$2) -> {
            dgf $$6;
            if ($$2.equals($$12)) {
                return true;
            }
            dtc $$3 = $$02.a_((jd)$$2);
            epe $$4 = $$02.b_((jd)$$2);
            if (!$$4.a(awk.a)) {
                return false;
            }
            dfy $$5 = $$3.b();
            if ($$5 instanceof dgf && !($$6 = (dgf)((Object)$$5)).a(null, $$02, (jd)$$2, $$3).e()) {
                return true;
            }
            if ($$3.b() instanceof dko) {
                $$02.a((jd)$$2, dga.a.o(), 3);
            } else if ($$3.a(dga.mc) || $$3.a(dga.md) || $$3.a(dga.bw) || $$3.a(dga.bx)) {
                dqh $$7 = $$3.t() ? $$02.c_((jd)$$2) : null;
                dno.a($$3, $$02, $$2, $$7);
                $$02.a((jd)$$2, dga.a.o(), 3);
            } else {
                return false;
            }
            return true;
        }) > 1;
    }
}

