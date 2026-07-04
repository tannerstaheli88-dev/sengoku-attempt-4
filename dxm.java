/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMaps
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.ints.Int2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class dxm {
    private Int2ObjectMap<bsr> a = new Int2ObjectLinkedOpenHashMap();
    private Int2ObjectMap<bsr> b = new Int2ObjectLinkedOpenHashMap();
    @Nullable
    private Int2ObjectMap<bsr> c;

    private void a() {
        if (this.c == this.a) {
            this.b.clear();
            for (Int2ObjectMap.Entry $$0 : Int2ObjectMaps.fastIterable(this.a)) {
                this.b.put($$0.getIntKey(), (Object)((bsr)$$0.getValue()));
            }
            Int2ObjectMap<bsr> $$1 = this.a;
            this.a = this.b;
            this.b = $$1;
        }
    }

    public void a(bsr $$0) {
        this.a();
        this.a.put($$0.an(), (Object)$$0);
    }

    public void b(bsr $$0) {
        this.a();
        this.a.remove($$0.an());
    }

    public boolean c(bsr $$0) {
        return this.a.containsKey($$0.an());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(Consumer<bsr> $$0) {
        if (this.c != null) {
            throw new UnsupportedOperationException("Only one concurrent iteration supported");
        }
        this.c = this.a;
        try {
            for (bsr $$1 : this.a.values()) {
                $$0.accept($$1);
            }
        }
        finally {
            this.c = null;
        }
    }
}

