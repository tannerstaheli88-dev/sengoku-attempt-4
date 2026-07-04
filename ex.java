/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  com.google.gson.internal.Streams
 *  com.google.gson.stream.JsonReader
 *  com.mojang.brigadier.StringReader
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.JsonOps
 */
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import java.io.Reader;
import java.io.StringReader;
import java.lang.reflect.Field;

public class ex {
    private static final Field a = ad.a(() -> {
        try {
            Field $$0 = JsonReader.class.getDeclaredField("pos");
            $$0.setAccessible(true);
            return $$0;
        }
        catch (NoSuchFieldException $$1) {
            throw new IllegalStateException("Couldn't get field 'pos' for JsonReader", $$1);
        }
    });
    private static final Field b = ad.a(() -> {
        try {
            Field $$0 = JsonReader.class.getDeclaredField("lineStart");
            $$0.setAccessible(true);
            return $$0;
        }
        catch (NoSuchFieldException $$1) {
            throw new IllegalStateException("Couldn't get field 'lineStart' for JsonReader", $$1);
        }
    });

    private static int a(JsonReader $$0) {
        try {
            return a.getInt($$0) - b.getInt($$0);
        }
        catch (IllegalAccessException $$1) {
            throw new IllegalStateException("Couldn't read position of JsonReader", $$1);
        }
    }

    public static <T> T a(jo.a $$0, com.mojang.brigadier.StringReader $$1, Codec<T> $$2) {
        JsonReader $$3 = new JsonReader((Reader)new StringReader($$1.getRemaining()));
        $$3.setLenient(false);
        try {
            JsonElement $$4 = Streams.parse((JsonReader)$$3);
            Object object = $$2.parse($$0.a(JsonOps.INSTANCE), (Object)$$4).getOrThrow(JsonParseException::new);
            return (T)object;
        }
        catch (StackOverflowError $$5) {
            throw new JsonParseException((Throwable)$$5);
        }
        finally {
            $$1.setCursor($$1.getCursor() + ex.a($$3));
        }
    }

    public static String a(com.mojang.brigadier.StringReader $$0, m $$1) {
        int $$2 = $$0.getCursor();
        while ($$0.canRead() && $$1.test($$0.peek())) {
            $$0.skip();
        }
        return $$0.getString().substring($$2, $$0.getCursor());
    }
}

