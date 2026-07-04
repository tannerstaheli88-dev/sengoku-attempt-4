/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import java.util.List;
import javax.annotation.Nullable;

public class doo
extends dfk {
    public static final MapCodec<doo> a = doo.b(doo::new);
    public static final dua<dsi> b = dts.by;
    public static final dtt c = dts.bA;

    public MapCodec<doo> a() {
        return a;
    }

    public doo(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)this.E.b()).a(b, dsi.a)).a(c, false));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(b, c);
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.c;
    }

    @Override
    @Nullable
    public dqh a(jd $$0, dtc $$1) {
        return new dsc($$0, $$1);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$02, dtc $$12, dqj<T> $$22) {
        dqi<T> dqi2;
        if ($$02 instanceof aqu) {
            aqu $$32 = (aqu)$$02;
            dqi2 = doo.a($$22, dqj.Q, (dcw $$1, jd $$2, dtc $$3, ? super E $$4) -> $$4.c().a($$32, $$2, (boolean)$$3.d(dts.bA).orElse(false)));
        } else {
            dqi2 = doo.a($$22, dqj.Q, (dcw $$0, jd $$1, dtc $$2, ? super E $$3) -> $$3.c().a($$0, $$1, (boolean)$$2.d(dts.bA).orElse(false)));
        }
        return dqi2;
    }

    @Override
    public void a(cuq $$0, cul.b $$1, List<wz> $$2, cwm $$3) {
        super.a($$0, $$1, $$2, $$3);
        ddp.a($$0, $$2, "spawn_data");
    }
}

