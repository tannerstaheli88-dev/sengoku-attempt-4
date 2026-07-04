/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

public class ms
implements ma {
    private final mc d;

    public ms(mc $$0) {
        this.d = $$0;
    }

    @Override
    public CompletableFuture<?> a(ly $$0) {
        JsonObject $$12 = new JsonObject();
        lt.aA.i().forEach($$1 -> $$12.add($$1.h().a().toString(), ms.a((jz)$$1.a())));
        Path $$2 = this.d.a(mc.b.c).resolve("registries.json");
        return ma.a($$0, (JsonElement)$$12, $$2);
    }

    private static <T> JsonElement a(jz<T> $$0) {
        JsonObject $$1 = new JsonObject();
        if ($$0 instanceof jh) {
            akr $$22 = ((jh)$$0).b();
            $$1.addProperty("default", $$22.toString());
        }
        int $$3 = lt.aA.a($$0);
        $$1.addProperty("protocol_id", (Number)$$3);
        JsonObject $$4 = new JsonObject();
        $$0.i().forEach($$2 -> {
            Object $$3 = $$2.a();
            int $$4 = $$0.a($$3);
            JsonObject $$5 = new JsonObject();
            $$5.addProperty("protocol_id", (Number)$$4);
            $$4.add($$2.h().a().toString(), (JsonElement)$$5);
        });
        $$1.add("entries", (JsonElement)$$4);
        return $$1;
    }

    @Override
    public final String a() {
        return "Registry Dump";
    }
}

