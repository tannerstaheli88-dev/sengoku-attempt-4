/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Sets;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;

public class cbg<T extends coj>
extends cam {
    private static final int a = 20;
    private static final float b = 1.0f;
    private final T c;
    private int d;

    public cbg(T $$0) {
        this.c = $$0;
        this.a(EnumSet.of(cam.a.a));
    }

    @Override
    public boolean b() {
        return ((btp)this.c).p() == null && !((bsr)this.c).cR() && ((coj)this.c).gB() && !((coj)this.c).gy().a() && !((aqu)((bsr)this.c).dO()).c(((bsr)this.c).do());
    }

    @Override
    public boolean c() {
        return ((coj)this.c).gB() && !((coj)this.c).gy().a() && ((bsr)this.c).dO() instanceof aqu && !((aqu)((bsr)this.c).dO()).c(((bsr)this.c).do());
    }

    @Override
    public void a() {
        if (((coj)this.c).gB()) {
            exc $$1;
            coi $$0 = ((coj)this.c).gy();
            if (((coj)this.c).ai > this.d) {
                this.d = ((coj)this.c).ai + 20;
                this.a($$0);
            }
            if (!((btw)this.c).gg() && ($$1 = cej.a(this.c, 15, 4, exc.c($$0.s()), 1.5707963705062866)) != null) {
                ((btp)this.c).N().a($$1.c, $$1.d, $$1.e, 1.0);
            }
        }
    }

    private void a(coi $$0) {
        if ($$0.u()) {
            HashSet $$12 = Sets.newHashSet();
            List<coj> $$2 = ((bsr)this.c).dO().a(coj.class, ((bsr)this.c).cK().g(16.0), $$1 -> !$$1.gB() && cok.a($$1, $$0));
            $$12.addAll($$2);
            for (coj $$3 : $$12) {
                $$0.a($$0.k(), $$3, null, true);
            }
        }
    }
}

