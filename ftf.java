/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2BooleanMap
 */
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import java.util.ArrayList;
import java.util.function.Consumer;

public class ftf
extends fod {
    private static final wz a = wz.c("selectWorld.experiments");
    private static final wz b = wz.c("selectWorld.experiments.info").a(n.m);
    private static final int c = 310;
    private final flz r = new flz(this);
    private final fod s;
    private final atp u;
    private final Consumer<atp> v;
    private final Object2BooleanMap<atm> w = new Object2BooleanLinkedOpenHashMap();

    public ftf(fod $$0, atp $$1, Consumer<atp> $$2) {
        super(a);
        this.s = $$0;
        this.u = $$1;
        this.v = $$2;
        for (atm $$3 : $$1.c()) {
            if ($$3.l() != atq.d) continue;
            this.w.put((Object)$$3, $$1.f().contains($$3));
        }
    }

    @Override
    protected void aT_() {
        this.r.a(a, this.o);
        fmd $$02 = this.r.c(fmd.d());
        $$02.a(new fjg(b, this.o).d(310), (fmc $$0) -> $$0.e(15));
        ftj.a $$13 = ftj.a(310).a(2, true).b(4);
        this.w.forEach(($$12, $$2) -> $$13.a(ftf.a($$12), () -> this.w.getBoolean($$12), (Boolean $$1) -> this.w.put($$12, $$1.booleanValue())).a($$12.c()));
        $$13.a($$02::a);
        fmd $$22 = this.r.b(fmd.e().a(8));
        $$22.a(fim.a(wy.d, (fim $$0) -> this.m()).a());
        $$22.a(fim.a(wy.e, (fim $$0) -> this.d()).a());
        this.r.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    private static wz a(atm $$0) {
        String $$1 = "dataPack." + $$0.g() + ".name";
        return grr.a($$1) ? wz.c($$1) : $$0.b();
    }

    @Override
    protected void c() {
        this.r.a();
    }

    @Override
    public wz i() {
        return wy.a(new wz[]{super.i(), b});
    }

    @Override
    public void d() {
        this.l.a(this.s);
    }

    private void m() {
        ArrayList<atm> $$0 = new ArrayList<atm>(this.u.f());
        ArrayList $$1 = new ArrayList();
        this.w.forEach(($$2, $$3) -> {
            $$0.remove($$2);
            if ($$3.booleanValue()) {
                $$1.add($$2);
            }
        });
        $$0.addAll(Lists.reverse($$1));
        this.u.b($$0.stream().map(atm::g).toList());
        this.v.accept(this.u);
    }
}

