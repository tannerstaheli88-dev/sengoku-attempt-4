/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.Collections;
import java.util.Map;
import java.util.function.Consumer;
import javax.annotation.Nullable;

class eya {
    private final Reference2ObjectOpenHashMap<exy, eyd> a = new Reference2ObjectOpenHashMap(16, 0.5f);

    eya() {
    }

    @Nullable
    public eyd a(exy $$0) {
        return (eyd)this.a.get((Object)$$0);
    }

    public eyd a(exy $$0, Consumer<eyd> $$12) {
        return (eyd)this.a.computeIfAbsent((Object)$$0, $$1 -> {
            eyd $$2 = new eyd();
            $$12.accept($$2);
            return $$2;
        });
    }

    public boolean b(exy $$0) {
        return this.a.remove((Object)$$0) != null;
    }

    public boolean a() {
        return !this.a.isEmpty();
    }

    public Object2IntMap<exy> b() {
        Object2IntOpenHashMap $$0 = new Object2IntOpenHashMap();
        this.a.forEach((arg_0, arg_1) -> eya.a((Object2IntMap)$$0, arg_0, arg_1));
        return $$0;
    }

    void a(exy $$0, eyd $$1) {
        this.a.put((Object)$$0, (Object)$$1);
    }

    Map<exy, eyd> c() {
        return Collections.unmodifiableMap(this.a);
    }

    private static /* synthetic */ void a(Object2IntMap $$0, exy $$1, eyd $$2) {
        $$0.put((Object)$$1, $$2.a());
    }
}

