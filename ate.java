/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 */
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;

public interface ate<T>
extends atd<T> {
    public JsonObject a(T var1);

    public static <T> ate<T> a(final String $$0, final Codec<T> $$1) {
        return new ate<T>(){

            @Override
            public String a() {
                return $$0;
            }

            @Override
            public T a(JsonObject $$02) {
                return $$1.parse((DynamicOps)JsonOps.INSTANCE, (Object)$$02).getOrThrow(JsonParseException::new);
            }

            @Override
            public JsonObject a(T $$02) {
                return ((JsonElement)$$1.encodeStart((DynamicOps)JsonOps.INSTANCE, $$02).getOrThrow(IllegalArgumentException::new)).getAsJsonObject();
            }
        };
    }
}

