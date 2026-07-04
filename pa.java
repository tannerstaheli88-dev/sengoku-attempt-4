/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.Encoder
 *  com.mojang.serialization.JsonOps
 */
import com.google.gson.JsonElement;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.JsonOps;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class pa
implements ma {
    private final mc d;
    private final CompletableFuture<jo.a> e;

    public pa(mc $$0, CompletableFuture<jo.a> $$1) {
        this.e = $$1;
        this.d = $$0;
    }

    @Override
    public CompletableFuture<?> a(ly $$0) {
        return this.e.thenCompose($$1 -> {
            akp $$2 = $$1.a(JsonOps.INSTANCE);
            return CompletableFuture.allOf((CompletableFuture[])akm.a.stream().flatMap($$3 -> this.a($$0, (jo.a)$$1, $$2, (akm.c)$$3).stream()).toArray(CompletableFuture[]::new));
        });
    }

    private <T> Optional<CompletableFuture<?>> a(ly $$0, jo.a $$1, DynamicOps<JsonElement> $$2, akm.c<T> $$3) {
        akq $$4 = $$3.a();
        return $$1.a($$4).map($$42 -> {
            mc.a $$5 = this.d.a($$4);
            return CompletableFuture.allOf((CompletableFuture[])$$42.b().map($$4 -> pa.a($$5.a($$4.h().a()), $$0, $$2, $$3.b(), $$4.a())).toArray(CompletableFuture[]::new));
        });
    }

    private static <E> CompletableFuture<?> a(Path $$0, ly $$12, DynamicOps<JsonElement> $$22, Encoder<E> $$3, E $$4) {
        return (CompletableFuture)$$3.encodeStart($$22, $$4).mapOrElse($$2 -> ma.a($$12, $$2, $$0), $$1 -> CompletableFuture.failedFuture(new IllegalStateException("Couldn't generate file '" + String.valueOf($$0) + "': " + $$1.message())));
    }

    @Override
    public final String a() {
        return "Registries";
    }
}

