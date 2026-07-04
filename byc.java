/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableSet
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class byc
extends bvh<cmk> {
    private Set<cul> c = ImmutableSet.of();

    public byc() {
        super((Map<ccs<?>, cct>)ImmutableMap.of(ccs.q, (Object)((Object)cct.a), ccs.h, (Object)((Object)cct.a)));
    }

    @Override
    protected boolean a(aqu $$0, cmk $$1) {
        return bvj.a($$1.dT(), ccs.q, bsx.bj);
    }

    @Override
    protected boolean a(aqu $$0, cmk $$1, long $$2) {
        return this.a($$0, $$1);
    }

    @Override
    protected void b(aqu $$0, cmk $$1, long $$2) {
        cmk $$3 = (cmk)$$1.dT().c(ccs.q).get();
        bvj.a((btn)$$1, $$3, 0.5f, 2);
        this.c = byc.a($$1, $$3);
    }

    @Override
    protected void c(aqu $$0, cmk $$1, long $$2) {
        cmk $$3 = (cmk)$$1.dT().c(ccs.q).get();
        if ($$1.g((bsr)$$3) > 5.0) {
            return;
        }
        bvj.a((btn)$$1, $$3, 0.5f, 2);
        $$1.a($$0, $$3, $$2);
        if ($$1.gC() && ($$1.gv().b() == cmn.g || $$3.gD())) {
            byc.a($$1, cmk.cf.keySet(), $$3);
        }
        if ($$3.gv().b() == cmn.g && $$1.x().a_(cut.pw) > cut.pw.q() / 2) {
            byc.a($$1, (Set<cul>)ImmutableSet.of((Object)cut.pw), $$3);
        }
        if (!this.c.isEmpty() && $$1.x().a(this.c)) {
            byc.a($$1, this.c, $$3);
        }
    }

    @Override
    protected void d(aqu $$0, cmk $$1, long $$2) {
        $$1.dT().b(ccs.q);
    }

    private static Set<cul> a(cmk $$0, cmk $$12) {
        ImmutableSet<cul> $$2 = $$12.gv().b().d();
        ImmutableSet<cul> $$3 = $$0.gv().b().d();
        return $$2.stream().filter($$1 -> !$$3.contains($$1)).collect(Collectors.toSet());
    }

    private static void a(cmk $$0, Set<cul> $$1, btn $$2) {
        bra $$3 = $$0.x();
        cuq $$4 = cuq.l;
        for (int $$5 = 0; $$5 < $$3.b(); ++$$5) {
            int $$9;
            cul $$7;
            cuq $$6 = $$3.a($$5);
            if ($$6.e() || !$$1.contains($$7 = $$6.g())) continue;
            if ($$6.H() > $$6.j() / 2) {
                int $$8 = $$6.H() / 2;
            } else {
                if ($$6.H() <= 24) continue;
                $$9 = $$6.H() - 24;
            }
            $$6.h($$9);
            $$4 = new cuq($$7, $$9);
            break;
        }
        if (!$$4.e()) {
            bvj.a((btn)$$0, $$4, $$2.dm());
        }
    }

    @Override
    protected /* synthetic */ void b(aqu aqu2, btn btn2, long l2) {
        this.d(aqu2, (cmk)btn2, l2);
    }

    @Override
    protected /* synthetic */ void d(aqu aqu2, btn btn2, long l2) {
        this.b(aqu2, (cmk)btn2, l2);
    }
}

