/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2BooleanMap
 *  it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap
 */
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import java.util.Set;

public final class aqo {
    private final Object2BooleanMap<aqv> a = new Object2BooleanOpenHashMap();

    public Set<aqv> a() {
        return this.a.keySet();
    }

    public void a(aqv $$0, boolean $$1) {
        this.a.put((Object)$$0, $$1);
    }

    public void a(aqv $$0) {
        this.a.removeBoolean((Object)$$0);
    }

    public void b(aqv $$0) {
        this.a.replace((Object)$$0, true);
    }

    public void c(aqv $$0) {
        this.a.replace((Object)$$0, false);
    }

    public boolean d(aqv $$0) {
        return this.a.getOrDefault((Object)$$0, true);
    }

    public boolean e(aqv $$0) {
        return this.a.getBoolean((Object)$$0);
    }
}

