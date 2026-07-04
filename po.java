/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public abstract class po
extends pz<dac> {
    public po(mc $$0, CompletableFuture<jo.a> $$1) {
        super($$0, lu.aL, $$1);
    }

    protected void a(jo.a $$0, akq<dac> ... $$12) {
        this.b(awh.a).a($$12);
        Set<akq<dac>> $$2 = Set.of($$12);
        List $$3 = $$0.b(lu.aL).b().filter($$1 -> !$$2.contains($$1.e().get())).map(jm::g).collect(Collectors.toList());
        if (!$$3.isEmpty()) {
            throw new IllegalStateException("Not all enchantments were registered for tooltip ordering. Missing: " + String.join((CharSequence)", ", $$3));
        }
    }
}

