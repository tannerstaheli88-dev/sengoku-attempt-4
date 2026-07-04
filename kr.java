/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectMaps
 *  it.unimi.dsi.fastutil.objects.ReferenceArraySet
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMaps;
import it.unimi.dsi.fastutil.objects.ReferenceArraySet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public final class kr
implements km {
    private final km c;
    private Reference2ObjectMap<kp<?>, Optional<?>> d;
    private boolean e;

    public kr(km $$0) {
        this($$0, Reference2ObjectMaps.emptyMap(), true);
    }

    private kr(km $$0, Reference2ObjectMap<kp<?>, Optional<?>> $$1, boolean $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    public static kr a(km $$0, kn $$1) {
        if (kr.a($$0, $$1.d)) {
            return new kr($$0, $$1.d, true);
        }
        kr $$2 = new kr($$0);
        $$2.a($$1);
        return $$2;
    }

    private static boolean a(km $$0, Reference2ObjectMap<kp<?>, Optional<?>> $$1) {
        for (Map.Entry $$2 : Reference2ObjectMaps.fastIterable($$1)) {
            Object $$3 = $$0.a((kp)$$2.getKey());
            Optional $$4 = (Optional)$$2.getValue();
            if ($$4.isPresent() && $$4.get().equals($$3)) {
                return false;
            }
            if (!$$4.isEmpty() || $$3 != null) continue;
            return false;
        }
        return true;
    }

    @Override
    @Nullable
    public <T> T a(kp<? extends T> $$0) {
        Optional $$1 = (Optional)this.d.get($$0);
        if ($$1 != null) {
            return $$1.orElse(null);
        }
        return this.c.a($$0);
    }

    @Nullable
    public <T> T b(kp<? super T> $$0, @Nullable T $$1) {
        Optional $$4;
        this.h();
        T $$2 = this.c.a($$0);
        if (Objects.equals($$1, $$2)) {
            Optional $$3 = (Optional)this.d.remove($$0);
        } else {
            $$4 = (Optional)this.d.put($$0, Optional.ofNullable($$1));
        }
        if ($$4 != null) {
            return $$4.orElse($$2);
        }
        return $$2;
    }

    @Nullable
    public <T> T d(kp<? extends T> $$0) {
        Optional $$3;
        this.h();
        T $$1 = this.c.a($$0);
        if ($$1 != null) {
            Optional $$2 = (Optional)this.d.put($$0, Optional.empty());
        } else {
            $$3 = (Optional)this.d.remove($$0);
        }
        if ($$3 != null) {
            return $$3.orElse(null);
        }
        return $$1;
    }

    public void a(kn $$0) {
        this.h();
        for (Map.Entry $$1 : Reference2ObjectMaps.fastIterable($$0.d)) {
            this.a((kp)$$1.getKey(), (Optional)$$1.getValue());
        }
    }

    private void a(kp<?> $$0, Optional<?> $$1) {
        Object $$2 = this.c.a($$0);
        if ($$1.isPresent()) {
            if ($$1.get().equals($$2)) {
                this.d.remove($$0);
            } else {
                this.d.put($$0, $$1);
            }
        } else if ($$2 != null) {
            this.d.put($$0, Optional.empty());
        } else {
            this.d.remove($$0);
        }
    }

    public void b(kn $$0) {
        this.h();
        this.d.clear();
        this.d.putAll($$0.d);
    }

    public void a(km $$0) {
        for (ks<?> $$1 : $$0) {
            $$1.a(this);
        }
    }

    private void h() {
        if (this.e) {
            this.d = new Reference2ObjectArrayMap(this.d);
            this.e = false;
        }
    }

    @Override
    public Set<kp<?>> b() {
        if (this.d.isEmpty()) {
            return this.c.b();
        }
        ReferenceArraySet $$0 = new ReferenceArraySet(this.c.b());
        for (Reference2ObjectMap.Entry $$1 : Reference2ObjectMaps.fastIterable(this.d)) {
            Optional $$2 = (Optional)$$1.getValue();
            if ($$2.isPresent()) {
                $$0.add((kp)$$1.getKey());
                continue;
            }
            $$0.remove($$1.getKey());
        }
        return $$0;
    }

    @Override
    public Iterator<ks<?>> iterator() {
        if (this.d.isEmpty()) {
            return this.c.iterator();
        }
        ArrayList<ks> $$0 = new ArrayList<ks>(this.d.size() + this.c.d());
        for (Reference2ObjectMap.Entry $$1 : Reference2ObjectMaps.fastIterable(this.d)) {
            if (!((Optional)$$1.getValue()).isPresent()) continue;
            $$0.add(ks.a((kp)$$1.getKey(), ((Optional)$$1.getValue()).get()));
        }
        for (ks $$2 : this.c) {
            if (this.d.containsKey($$2.a())) continue;
            $$0.add($$2);
        }
        return $$0.iterator();
    }

    @Override
    public int d() {
        int $$0 = this.c.d();
        for (Reference2ObjectMap.Entry $$1 : Reference2ObjectMaps.fastIterable(this.d)) {
            boolean $$3;
            boolean $$2 = ((Optional)$$1.getValue()).isPresent();
            if ($$2 == ($$3 = this.c.b((kp)$$1.getKey()))) continue;
            $$0 += $$2 ? 1 : -1;
        }
        return $$0;
    }

    public kn f() {
        if (this.d.isEmpty()) {
            return kn.a;
        }
        this.e = true;
        return new kn(this.d);
    }

    public kr g() {
        this.e = true;
        return new kr(this.c, this.d, true);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof kr)) return false;
        kr $$1 = (kr)$$0;
        if (!this.c.equals($$1.c)) return false;
        if (!this.d.equals($$1.d)) return false;
        return true;
    }

    public int hashCode() {
        return this.c.hashCode() + this.d.hashCode() * 31;
    }

    public String toString() {
        return "{" + this.c().map(ks::toString).collect(Collectors.joining(", ")) + "}";
    }
}

