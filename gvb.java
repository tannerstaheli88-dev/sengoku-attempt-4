/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class gvb {
    private final auh a;
    private final Map<akr, CompletableFuture<ezj>> b = Maps.newHashMap();

    public gvb(auh $$0) {
        this.a = $$0;
    }

    public CompletableFuture<ezj> a(akr $$02) {
        return this.b.computeIfAbsent($$02, $$0 -> CompletableFuture.supplyAsync(() -> {
            try (InputStream $$1 = this.a.open((akr)$$0);){
                ezj ezj2;
                try (guy $$2 = new guy($$1);){
                    ByteBuffer $$3 = $$2.b();
                    ezj2 = new ezj($$3, $$2.a());
                }
                return ezj2;
            }
            catch (IOException $$4) {
                throw new CompletionException($$4);
            }
        }, ad.i()));
    }

    public CompletableFuture<gut> a(akr $$0, boolean $$1) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                InputStream $$2 = this.a.open($$0);
                return $$1 ? new guz(guy::new, $$2) : new guy($$2);
            }
            catch (IOException $$3) {
                throw new CompletionException($$3);
            }
        }, ad.i());
    }

    public void a() {
        this.b.values().forEach($$0 -> $$0.thenAccept(ezj::b));
        this.b.clear();
    }

    public CompletableFuture<?> a(Collection<gtx> $$02) {
        return CompletableFuture.allOf((CompletableFuture[])$$02.stream().map($$0 -> this.a($$0.b())).toArray(CompletableFuture[]::new));
    }
}

