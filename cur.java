/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.Hash$Strategy
 *  it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.Hash;
import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenCustomHashSet;
import java.util.Set;
import javax.annotation.Nullable;

public class cur {
    private static final Hash.Strategy<? super cuq> a = new Hash.Strategy<cuq>(){

        public int a(@Nullable cuq $$0) {
            return cuq.a($$0);
        }

        public boolean a(@Nullable cuq $$0, @Nullable cuq $$1) {
            return $$0 == $$1 || $$0 != null && $$1 != null && $$0.e() == $$1.e() && cuq.c($$0, $$1);
        }

        public /* synthetic */ boolean equals(@Nullable Object object, @Nullable Object object2) {
            return this.a((cuq)object, (cuq)object2);
        }

        public /* synthetic */ int hashCode(@Nullable Object object) {
            return this.a((cuq)object);
        }
    };

    public static Set<cuq> a() {
        return new ObjectLinkedOpenCustomHashSet(a);
    }
}

