/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public abstract class pv
extends pu<cul> {
    private final CompletableFuture<pz.c<dfy>> d;
    private final Map<awu<dfy>, awu<cul>> g = new HashMap<awu<dfy>, awu<cul>>();

    public pv(mc $$02, CompletableFuture<jo.a> $$1, CompletableFuture<pz.c<dfy>> $$2) {
        super($$02, lu.K, $$1, (T $$0) -> $$0.o().h());
        this.d = $$2;
    }

    public pv(mc $$02, CompletableFuture<jo.a> $$1, CompletableFuture<pz.c<cul>> $$2, CompletableFuture<pz.c<dfy>> $$3) {
        super($$02, lu.K, $$1, $$2, $$0 -> $$0.o().h());
        this.d = $$3;
    }

    protected void a(awu<dfy> $$0, awu<cul> $$1) {
        this.g.put($$0, $$1);
    }

    @Override
    protected CompletableFuture<jo.a> b() {
        return super.b().thenCombine(this.d, ($$0, $$12) -> {
            this.g.forEach(($$1, $$2) -> {
                awr $$3 = this.c($$2);
                Optional $$4 = (Optional)$$12.apply($$1);
                ((awr)$$4.orElseThrow(() -> new IllegalStateException("Missing block tag " + String.valueOf($$2.b())))).b().forEach($$3::a);
            });
            return $$0;
        });
    }
}

