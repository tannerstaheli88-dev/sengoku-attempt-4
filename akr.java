/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 */
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import io.netty.buffer.ByteBuf;
import java.lang.reflect.Type;
import java.util.function.UnaryOperator;
import javax.annotation.Nullable;

public final class akr
implements Comparable<akr> {
    public static final Codec<akr> a = Codec.STRING.comapFlatMap(akr::d, akr::toString).stable();
    public static final yx<ByteBuf, akr> b = yv.l.a(akr::a, akr::toString);
    public static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("argument.id.invalid"));
    public static final char d = ':';
    public static final String e = "minecraft";
    public static final String f = "realms";
    private final String h;
    private final String i;

    private akr(String $$0, String $$1) {
        assert (akr.j($$0));
        assert (akr.i($$1));
        this.h = $$0;
        this.i = $$1;
    }

    private static akr d(String $$0, String $$1) {
        return new akr(akr.e($$0, $$1), akr.f($$0, $$1));
    }

    public static akr a(String $$0, String $$1) {
        return akr.d($$0, $$1);
    }

    public static akr a(String $$0) {
        return akr.a($$0, ':');
    }

    public static akr b(String $$0) {
        return new akr(e, akr.f(e, $$0));
    }

    @Nullable
    public static akr c(String $$0) {
        return akr.b($$0, ':');
    }

    @Nullable
    public static akr b(String $$0, String $$1) {
        if (akr.j($$0) && akr.i($$1)) {
            return new akr($$0, $$1);
        }
        return null;
    }

    public static akr a(String $$0, char $$1) {
        int $$2 = $$0.indexOf($$1);
        if ($$2 >= 0) {
            String $$3 = $$0.substring($$2 + 1);
            if ($$2 != 0) {
                String $$4 = $$0.substring(0, $$2);
                return akr.d($$4, $$3);
            }
            return akr.b($$3);
        }
        return akr.b($$0);
    }

    @Nullable
    public static akr b(String $$0, char $$1) {
        int $$2 = $$0.indexOf($$1);
        if ($$2 >= 0) {
            String $$3 = $$0.substring($$2 + 1);
            if (!akr.i($$3)) {
                return null;
            }
            if ($$2 != 0) {
                String $$4 = $$0.substring(0, $$2);
                return akr.j($$4) ? new akr($$4, $$3) : null;
            }
            return new akr(e, $$3);
        }
        return akr.i($$0) ? new akr(e, $$0) : null;
    }

    public static DataResult<akr> d(String $$0) {
        try {
            return DataResult.success((Object)akr.a($$0));
        }
        catch (aa $$1) {
            return DataResult.error(() -> "Not a valid resource location: " + $$0 + " " + $$1.getMessage());
        }
    }

    public String a() {
        return this.i;
    }

    public String b() {
        return this.h;
    }

    public akr e(String $$0) {
        return new akr(this.h, akr.f(this.h, $$0));
    }

    public akr a(UnaryOperator<String> $$0) {
        return this.e((String)$$0.apply(this.i));
    }

    public akr f(String $$0) {
        return this.e($$0 + this.i);
    }

    public akr g(String $$0) {
        return this.e(this.i + $$0);
    }

    public String toString() {
        return this.h + ":" + this.i;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 instanceof akr) {
            akr $$1 = (akr)$$0;
            return this.h.equals($$1.h) && this.i.equals($$1.i);
        }
        return false;
    }

    public int hashCode() {
        return 31 * this.h.hashCode() + this.i.hashCode();
    }

    public int a(akr $$0) {
        int $$1 = this.i.compareTo($$0.i);
        if ($$1 == 0) {
            $$1 = this.h.compareTo($$0.h);
        }
        return $$1;
    }

    public String c() {
        return this.toString().replace('/', '_').replace(':', '_');
    }

    public String d() {
        return this.h + "." + this.i;
    }

    public String e() {
        return this.h.equals(e) ? this.i : this.d();
    }

    public String h(String $$0) {
        return $$0 + "." + this.d();
    }

    public String c(String $$0, String $$1) {
        return $$0 + "." + this.d() + "." + $$1;
    }

    private static String c(StringReader $$0) {
        int $$1 = $$0.getCursor();
        while ($$0.canRead() && akr.a($$0.peek())) {
            $$0.skip();
        }
        return $$0.getString().substring($$1, $$0.getCursor());
    }

    public static akr a(StringReader $$0) throws CommandSyntaxException {
        int $$1 = $$0.getCursor();
        String $$2 = akr.c($$0);
        try {
            return akr.a($$2);
        }
        catch (aa $$3) {
            $$0.setCursor($$1);
            throw c.createWithContext((ImmutableStringReader)$$0);
        }
    }

    public static akr b(StringReader $$0) throws CommandSyntaxException {
        int $$1 = $$0.getCursor();
        String $$2 = akr.c($$0);
        if ($$2.isEmpty()) {
            throw c.createWithContext((ImmutableStringReader)$$0);
        }
        try {
            return akr.a($$2);
        }
        catch (aa $$3) {
            $$0.setCursor($$1);
            throw c.createWithContext((ImmutableStringReader)$$0);
        }
    }

    public static boolean a(char $$0) {
        return $$0 >= '0' && $$0 <= '9' || $$0 >= 'a' && $$0 <= 'z' || $$0 == '_' || $$0 == ':' || $$0 == '/' || $$0 == '.' || $$0 == '-';
    }

    public static boolean i(String $$0) {
        for (int $$1 = 0; $$1 < $$0.length(); ++$$1) {
            if (akr.b($$0.charAt($$1))) continue;
            return false;
        }
        return true;
    }

    public static boolean j(String $$0) {
        for (int $$1 = 0; $$1 < $$0.length(); ++$$1) {
            if (akr.c($$0.charAt($$1))) continue;
            return false;
        }
        return true;
    }

    private static String e(String $$0, String $$1) {
        if (!akr.j($$0)) {
            throw new aa("Non [a-z0-9_.-] character in namespace of location: " + $$0 + ":" + $$1);
        }
        return $$0;
    }

    public static boolean b(char $$0) {
        return $$0 == '_' || $$0 == '-' || $$0 >= 'a' && $$0 <= 'z' || $$0 >= '0' && $$0 <= '9' || $$0 == '/' || $$0 == '.';
    }

    private static boolean c(char $$0) {
        return $$0 == '_' || $$0 == '-' || $$0 >= 'a' && $$0 <= 'z' || $$0 >= '0' && $$0 <= '9' || $$0 == '.';
    }

    private static String f(String $$0, String $$1) {
        if (!akr.i($$1)) {
            throw new aa("Non [a-z0-9/._-] character in path of location: " + $$0 + ":" + $$1);
        }
        return $$1;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((akr)object);
    }

    public static class a
    implements JsonDeserializer<akr>,
    JsonSerializer<akr> {
        public akr a(JsonElement $$0, Type $$1, JsonDeserializationContext $$2) throws JsonParseException {
            return akr.a(aye.a($$0, "location"));
        }

        public JsonElement a(akr $$0, Type $$1, JsonSerializationContext $$2) {
            return new JsonPrimitive($$0.toString());
        }

        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.a((akr)object, type, jsonSerializationContext);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }
}

