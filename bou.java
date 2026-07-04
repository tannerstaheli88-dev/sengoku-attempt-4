/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.ObjectOpenHashSet
 */
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class bou {
    private final Set<String> a = new ObjectOpenHashSet();

    public Set<bom> a(Supplier<bnd> $$02) {
        Set<bom> $$12 = $$02.get().e().stream().filter($$0 -> !this.a.contains($$0.getLeft())).map($$1 -> bou.a($$02, (String)$$1.getLeft(), (bol)((Object)((Object)$$1.getRight())))).collect(Collectors.toSet());
        for (bom $$2 : $$12) {
            this.a.add($$2.d());
        }
        return $$12;
    }

    private static bom a(Supplier<bnd> $$0, String $$1, bol $$2) {
        return bom.a($$1, $$2, () -> {
            bmy.a $$2 = ((bnd)$$0.get()).c($$1);
            return $$2 == null ? 0.0 : (double)$$2.b() / (double)azp.b;
        });
    }
}

