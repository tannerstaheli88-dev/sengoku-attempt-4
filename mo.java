/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 */
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

public class mo
implements ma {
    private final mc d;
    private final CompletableFuture<jo.a> e;

    public mo(mc $$0, CompletableFuture<jo.a> $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    @Override
    public CompletableFuture<?> a(ly $$0) {
        Path $$1 = this.d.a(mc.b.c).resolve("blocks.json");
        return this.e.thenCompose($$22 -> {
            JsonObject $$3 = new JsonObject();
            akp $$4 = $$22.a(JsonOps.INSTANCE);
            $$22.b(lu.f).b().forEach($$2 -> {
                JsonObject $$3 = new JsonObject();
                dtd<dfy, dtc> $$4 = ((dfy)$$2.a()).l();
                if (!$$4.d().isEmpty()) {
                    JsonObject $$5 = new JsonObject();
                    for (duf duf2 : $$4.d()) {
                        JsonArray $$7 = new JsonArray();
                        for (Comparable $$8 : duf2.a()) {
                            $$7.add(ad.a(duf2, (Object)$$8));
                        }
                        $$5.add(duf2.f(), (JsonElement)$$7);
                    }
                    $$3.add("properties", (JsonElement)$$5);
                }
                JsonArray $$9 = new JsonArray();
                for (dtc dtc2 : $$4.a()) {
                    JsonObject $$11 = new JsonObject();
                    JsonObject $$122 = new JsonObject();
                    for (duf<?> $$13 : $$4.d()) {
                        $$122.addProperty($$13.f(), ad.a($$13, dtc2.c($$13)));
                    }
                    if ($$122.size() > 0) {
                        $$11.add("properties", (JsonElement)$$122);
                    }
                    $$11.addProperty("id", (Number)dfy.i(dtc2));
                    if (dtc2 == ((dfy)$$2.a()).o()) {
                        $$11.addProperty("default", Boolean.valueOf(true));
                    }
                    $$9.add((JsonElement)$$11);
                }
                $$3.add("states", (JsonElement)$$9);
                String $$14 = $$2.g();
                JsonElement jsonElement = (JsonElement)dfz.a.codec().encodeStart((DynamicOps)$$4, (Object)((dfy)$$2.a())).getOrThrow($$1 -> new AssertionError((Object)("Failed to serialize block " + $$14 + " (is type registered in BlockTypes?): " + $$1)));
                $$3.add("definition", jsonElement);
                $$3.add($$14, (JsonElement)$$3);
            });
            return ma.a($$0, (JsonElement)$$3, $$1);
        });
    }

    @Override
    public final String a() {
        return "Block List";
    }
}

