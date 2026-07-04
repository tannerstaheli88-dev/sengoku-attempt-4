/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.ints.IntList
 *  it.unimi.dsi.fastutil.ints.IntListIterator
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.util.ArrayList;
import javax.annotation.Nullable;

public class akf<I extends czc, R extends cyz<I>>
implements ake<Integer> {
    private static final int d = -1;
    protected final cnb a = new cnb();
    protected cmw b;
    protected cri<I, R> c;

    public akf(cri<I, R> $$0) {
        this.c = $$0;
    }

    public void a(aqv $$0, @Nullable czb<R> $$1, boolean $$2) {
        if ($$1 == null || !$$0.J().b($$1)) {
            return;
        }
        this.b = $$0.fY();
        if (!this.b() && !$$0.f()) {
            return;
        }
        this.a.a();
        $$0.fY().a(this.a);
        this.c.a(this.a);
        if (this.a.a((cyz<?>)$$1.b(), null)) {
            this.a($$1, $$2);
        } else {
            this.a();
            $$0.c.b(new adt($$0.cd.j, $$1));
        }
        $$0.fY().e();
    }

    protected void a() {
        for (int $$0 = 0; $$0 < this.c.p(); ++$$0) {
            if (!this.c.e($$0)) continue;
            cuq $$1 = this.c.b($$0).g().s();
            this.b.a($$1, false);
            this.c.b($$0).f($$1);
        }
        this.c.l();
    }

    protected void a(czb<R> $$0, boolean $$1) {
        boolean $$2 = this.c.a($$0);
        int $$3 = this.a.a($$0, null);
        if ($$2) {
            for (int $$4 = 0; $$4 < this.c.o() * this.c.n() + 1; ++$$4) {
                cuq $$5;
                if ($$4 == this.c.m() || ($$5 = this.c.b($$4).g()).e() || Math.min($$3, $$5.j()) >= $$5.H() + 1) continue;
                return;
            }
        }
        int $$6 = this.a($$1, $$3, $$2);
        IntArrayList $$7 = new IntArrayList();
        if (this.a.a((cyz<?>)$$0.b(), (IntList)$$7, $$6)) {
            int $$8 = $$6;
            IntListIterator intListIterator = $$7.iterator();
            while (intListIterator.hasNext()) {
                int $$11;
                int $$9 = (Integer)intListIterator.next();
                cuq $$10 = cnb.a($$9);
                if ($$10.e() || ($$11 = $$10.j()) >= $$8) continue;
                $$8 = $$11;
            }
            $$6 = $$8;
            if (this.a.a((cyz<?>)$$0.b(), (IntList)$$7, $$6)) {
                this.a();
                this.a(this.c.n(), this.c.o(), this.c.m(), $$0, $$7.iterator(), $$6);
            }
        }
    }

    @Override
    public void a(Integer $$0, int $$1, int $$2, int $$3, int $$4) {
        crq $$5 = this.c.b($$1);
        cuq $$6 = cnb.a($$0);
        if ($$6.e()) {
            return;
        }
        int $$7 = $$2;
        while ($$7 > 0) {
            if (($$7 = this.a($$5, $$6, $$7)) != -1) continue;
            return;
        }
    }

    protected int a(boolean $$0, int $$1, boolean $$2) {
        int $$3 = 1;
        if ($$0) {
            $$3 = $$1;
        } else if ($$2) {
            $$3 = Integer.MAX_VALUE;
            for (int $$4 = 0; $$4 < this.c.n() * this.c.o() + 1; ++$$4) {
                cuq $$5;
                if ($$4 == this.c.m() || ($$5 = this.c.b($$4).g()).e() || $$3 <= $$5.H()) continue;
                $$3 = $$5.H();
            }
            if ($$3 != Integer.MAX_VALUE) {
                ++$$3;
            }
        }
        return $$3;
    }

    protected int a(crq $$0, cuq $$1, int $$2) {
        int $$6;
        int $$3 = this.b.d($$1);
        if ($$3 == -1) {
            return -1;
        }
        cuq $$4 = this.b.a($$3);
        if ($$2 < $$4.H()) {
            this.b.a($$3, $$2);
            int $$5 = $$2;
        } else {
            this.b.b($$3);
            $$6 = $$4.H();
        }
        if ($$0.g().e()) {
            $$0.f($$4.c($$6));
        } else {
            $$0.g().g($$6);
        }
        return $$2 - $$6;
    }

    private boolean b() {
        ArrayList $$0 = Lists.newArrayList();
        int $$1 = this.c();
        for (int $$2 = 0; $$2 < this.c.n() * this.c.o() + 1; ++$$2) {
            cuq $$3;
            if ($$2 == this.c.m() || ($$3 = this.c.b($$2).g().s()).e()) continue;
            int $$4 = this.b.e($$3);
            if ($$4 == -1 && $$0.size() <= $$1) {
                for (cuq $$5 : $$0) {
                    if (!cuq.b($$5, $$3) || $$5.H() == $$5.j() || $$5.H() + $$3.H() > $$5.j()) continue;
                    $$5.g($$3.H());
                    $$3.e(0);
                    break;
                }
                if ($$3.e()) continue;
                if ($$0.size() < $$1) {
                    $$0.add($$3);
                    continue;
                }
                return false;
            }
            if ($$4 != -1) continue;
            return false;
        }
        return true;
    }

    private int c() {
        int $$0 = 0;
        for (cuq $$1 : this.b.h) {
            if (!$$1.e()) continue;
            ++$$0;
        }
        return $$0;
    }
}

