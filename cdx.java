/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntOpenHashSet
 *  it.unimi.dsi.fastutil.ints.IntSet
 */
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;

public class cdx {
    private final btp a;
    private final IntSet b = new IntOpenHashSet();
    private final IntSet c = new IntOpenHashSet();

    public cdx(btp $$0) {
        this.a = $$0;
    }

    public void a() {
        this.b.clear();
        this.c.clear();
    }

    public boolean a(bsr $$0) {
        int $$1 = $$0.an();
        if (this.b.contains($$1)) {
            return true;
        }
        if (this.c.contains($$1)) {
            return false;
        }
        this.a.dO().ag().a("hasLineOfSight");
        boolean $$2 = this.a.F($$0);
        this.a.dO().ag().c();
        if ($$2) {
            this.b.add($$1);
        } else {
            this.c.add($$1);
        }
        return $$2;
    }
}

