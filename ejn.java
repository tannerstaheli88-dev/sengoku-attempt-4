/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import java.util.List;
import java.util.Locale;
import org.slf4j.Logger;

public class ejn
extends ejv {
    private static final Logger d = LogUtils.getLogger();
    protected final ekz a;
    protected jd b;
    private final int h;
    protected final dmm c;
    private final List<eku> i = Lists.newArrayList();
    private final enu j;
    private final end k;

    public ejn(enu $$0, ekz $$1, jd $$2, int $$3, dmm $$4, ejj $$5, end $$6) {
        super(eki.ad, 0, $$5);
        this.j = $$0;
        this.a = $$1;
        this.b = $$2;
        this.h = $$3;
        this.c = $$4;
        this.k = $$6;
    }

    public ejn(ekh $$02, ub $$12) {
        super(eki.ad, $$12);
        this.j = $$02.c();
        this.b = new jd($$12.h("PosX"), $$12.h("PosY"), $$12.h("PosZ"));
        this.h = $$12.h("ground_level_delta");
        akp<uy> $$2 = $$02.b().a(up.a);
        this.a = (ekz)ekz.f.parse($$2, (Object)$$12.p("pool_element")).getPartialOrThrow($$0 -> new IllegalStateException("Invalid pool element found: " + $$0));
        this.c = dmm.valueOf($$12.l("rotation"));
        this.f = this.a.a(this.j, this.b, this.c);
        uh $$3 = $$12.c("junctions", 10);
        this.i.clear();
        $$3.forEach($$1 -> this.i.add(eku.a(new Dynamic($$2, $$1))));
        this.k = end.c.parse((DynamicOps)up.a, (Object)$$12.c("liquid_settings")).result().orElse(els.e);
    }

    @Override
    protected void a(ekh $$0, ub $$12) {
        $$12.a("PosX", this.b.u());
        $$12.a("PosY", this.b.v());
        $$12.a("PosZ", this.b.w());
        $$12.a("ground_level_delta", this.h);
        akp<uy> $$2 = $$0.b().a(up.a);
        ekz.f.encodeStart($$2, (Object)this.a).resultOrPartial(arg_0 -> ((Logger)d).error(arg_0)).ifPresent($$1 -> $$12.a("pool_element", (uy)$$1));
        $$12.a("rotation", this.c.name());
        uh $$3 = new uh();
        for (eku $$4 : this.i) {
            $$3.add((uy)$$4.a($$2).getValue());
        }
        $$12.a("junctions", $$3);
        if (this.k != els.e) {
            $$12.a("liquid_settings", (uy)end.c.encodeStart((DynamicOps)up.a, (Object)this.k).getOrThrow());
        }
    }

    @Override
    public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
        this.a($$0, $$1, $$2, $$3, $$4, $$6, false);
    }

    public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, jd $$5, boolean $$6) {
        this.a.a(this.j, $$0, $$1, $$2, this.b, $$5, this.c, $$4, $$3, this.k, $$6);
    }

    @Override
    public void a(int $$0, int $$1, int $$2) {
        super.a($$0, $$1, $$2);
        this.b = this.b.b($$0, $$1, $$2);
    }

    @Override
    public dmm a() {
        return this.c;
    }

    public String toString() {
        return String.format(Locale.ROOT, "<%s | %s | %s | %s>", this.getClass().getSimpleName(), this.b, this.c, this.a);
    }

    public ekz b() {
        return this.a;
    }

    public jd c() {
        return this.b;
    }

    public int d() {
        return this.h;
    }

    public void a(eku $$0) {
        this.i.add($$0);
    }

    public List<eku> e() {
        return this.i;
    }
}

