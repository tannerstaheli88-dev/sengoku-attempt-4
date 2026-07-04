/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.ints.IntList
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;

class ih<T extends ev<T>> {
    @Nullable
    private List<hw<T>> a = new ArrayList<hw<T>>();
    @Nullable
    private List<ij.a<T>> b;
    private final List<String> c = new ArrayList<String>();

    ih() {
    }

    public void a(hw<T> $$0) {
        if (this.b != null) {
            this.b.add(new ij.c<T>($$0));
        } else {
            this.a.add($$0);
        }
    }

    private int a(String $$0) {
        int $$1 = this.c.indexOf($$0);
        if ($$1 == -1) {
            $$1 = this.c.size();
            this.c.add($$0);
        }
        return $$1;
    }

    private IntList a(List<String> $$0) {
        IntArrayList $$1 = new IntArrayList($$0.size());
        for (String $$2 : $$0) {
            $$1.add(this.a($$2));
        }
        return $$1;
    }

    public void a(String $$0, int $$1, T $$2) {
        il $$3 = il.a($$0, $$1);
        if (this.a != null) {
            this.b = new ArrayList<ij.a<T>>(this.a.size() + 1);
            for (hw<T> $$4 : this.a) {
                this.b.add(new ij.c<T>($$4));
            }
            this.a = null;
        }
        this.b.add(new ij.b<T>($$3, this.a($$3.b()), $$2));
    }

    public ig<T> a(akr $$0) {
        if (this.b != null) {
            return new ij<T>($$0, this.b, this.c);
        }
        return new ik<T>($$0, this.a);
    }
}

