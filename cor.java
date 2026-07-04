/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.ints.Int2ObjectAVLTreeMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.Int2ObjectAVLTreeMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap;
import java.util.Collection;
import java.util.List;

public class cor {
    private final List<coo> a = Lists.newArrayList();
    private int b;

    public ImmutableList<coo> a() {
        return ImmutableList.copyOf(this.a);
    }

    public cor a(int $$0, float $$1) {
        this.a.add(new coo($$0, $$1));
        this.b();
        return this;
    }

    public cor a(Collection<coo> $$0) {
        this.a.addAll($$0);
        this.b();
        return this;
    }

    private void b() {
        Int2ObjectAVLTreeMap $$0 = new Int2ObjectAVLTreeMap();
        this.a.forEach(arg_0 -> cor.a((Int2ObjectSortedMap)$$0, arg_0));
        this.a.clear();
        this.a.addAll((Collection<coo>)$$0.values());
        this.b = 0;
    }

    public float a(int $$0) {
        coo $$7;
        if (this.a.size() <= 0) {
            return 0.0f;
        }
        coo $$1 = this.a.get(this.b);
        coo $$2 = this.a.get(this.a.size() - 1);
        boolean $$3 = $$0 < $$1.a();
        int $$4 = $$3 ? 0 : this.b;
        float $$5 = $$3 ? $$2.b() : $$1.b();
        int $$6 = $$4;
        while ($$6 < this.a.size() && ($$7 = this.a.get($$6)).a() <= $$0) {
            this.b = $$6++;
            $$5 = $$7.b();
        }
        return $$5;
    }

    private static /* synthetic */ void a(Int2ObjectSortedMap $$0, coo $$1) {
        $$0.put($$1.a(), (Object)$$1);
    }
}

