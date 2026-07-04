/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class dxy
implements dyc {
    private final List<dyb> b = Lists.newArrayList();
    private final Set<dyb> c = Sets.newHashSet();
    private final List<dyb> d = Lists.newArrayList();
    private boolean e;
    private final aqu f;
    private final int g;
    private final a h;

    public dxy(aqu $$0, int $$1, a $$2) {
        this.f = $$0;
        this.g = $$1;
        this.h = $$2;
    }

    @Override
    public boolean a() {
        return this.b.isEmpty();
    }

    @Override
    public void a(dyb $$0) {
        if (this.e) {
            this.d.add($$0);
        } else {
            this.b.add($$0);
        }
        agf.a((dcw)this.f, $$0);
    }

    @Override
    public void b(dyb $$0) {
        if (this.e) {
            this.c.add($$0);
        } else {
            this.b.remove($$0);
        }
        if (this.b.isEmpty()) {
            this.h.apply(this.g);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean a(jm<dxz> $$0, exc $$1, dxz.a $$2, dyc.a $$3) {
        this.e = true;
        boolean $$4 = false;
        try {
            Iterator<dyb> $$5 = this.b.iterator();
            while ($$5.hasNext()) {
                dyb $$6 = $$5.next();
                if (this.c.remove($$6)) {
                    $$5.remove();
                    continue;
                }
                Optional<exc> $$7 = dxy.a(this.f, $$1, $$6);
                if (!$$7.isPresent()) continue;
                $$3.visit($$6, $$7.get());
                $$4 = true;
            }
        }
        finally {
            this.e = false;
        }
        if (!this.d.isEmpty()) {
            this.b.addAll(this.d);
            this.d.clear();
        }
        if (!this.c.isEmpty()) {
            this.b.removeAll(this.c);
            this.c.clear();
        }
        return $$4;
    }

    private static Optional<exc> a(aqu $$0, exc $$1, dyb $$2) {
        int $$5;
        Optional<exc> $$3 = $$2.a().a($$0);
        if ($$3.isEmpty()) {
            return Optional.empty();
        }
        double $$4 = jd.a($$3.get()).j(jd.a($$1));
        if ($$4 > (double)($$5 = $$2.b() * $$2.b())) {
            return Optional.empty();
        }
        return $$3;
    }

    @FunctionalInterface
    public static interface a {
        public void apply(int var1);
    }
}

