/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Set;
import javax.annotation.Nullable;

public class ah {
    private final ag a;
    @Nullable
    private final ah b;
    private final Set<ah> c = new ReferenceOpenHashSet();

    @VisibleForTesting
    public ah(ag $$0, @Nullable ah $$1) {
        this.a = $$0;
        this.b = $$1;
    }

    public af a() {
        return this.a.b();
    }

    public ag b() {
        return this.a;
    }

    @Nullable
    public ah c() {
        return this.b;
    }

    public ah d() {
        return ah.a(this);
    }

    public static ah a(ah $$0) {
        ah $$1 = $$0;
        ah $$2;
        while (($$2 = $$1.c()) != null) {
            $$1 = $$2;
        }
        return $$1;
    }

    public Iterable<ah> e() {
        return this.c;
    }

    @VisibleForTesting
    public void b(ah $$0) {
        this.c.add($$0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof ah)) return false;
        ah $$1 = (ah)$$0;
        if (!this.a.equals($$1.a)) return false;
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.a().toString();
    }
}

