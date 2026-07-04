/*
 * Decompiled with CFR 0.152.
 */
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class pb {
    public static CompletableFuture<kc.g> a(CompletableFuture<jo.a> $$0, kc $$1) {
        return $$0.thenApply($$12 -> {
            ka.b $$2 = ka.a(lt.aA);
            je.a $$3 = new je.a();
            akm.a.forEach($$1 -> $$1.a($$3::a));
            kc.g $$4 = $$1.a($$2, (jo.a)$$12, $$3);
            jo.a $$5 = $$4.a();
            Optional<jo.b<ddw>> $$6 = $$5.a(lu.aF);
            Optional<jo.b<eiv>> $$7 = $$5.a(lu.aQ);
            if ($$6.isPresent() || $$7.isPresent()) {
                pd.a((jn<eiv>)$$7.orElseGet(() -> $$12.b(lu.aQ)), $$6.orElseGet(() -> $$12.b(lu.aF)));
            }
            return $$4;
        });
    }
}

