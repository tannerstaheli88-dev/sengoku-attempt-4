/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  com.google.gson.stream.JsonReader
 *  com.mojang.brigadier.Message
 *  com.mojang.serialization.JsonOps
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.stream.JsonReader;
import com.mojang.brigadier.Message;
import com.mojang.serialization.JsonOps;
import java.io.Reader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;

public interface wz
extends Message,
xe {
    public xw a();

    public xa b();

    @Override
    default public String getString() {
        return xe.super.getString();
    }

    default public String a(int $$0) {
        StringBuilder $$1 = new StringBuilder();
        this.a((String $$2) -> {
            int $$3 = $$0 - $$1.length();
            if ($$3 <= 0) {
                return a;
            }
            $$1.append($$2.length() <= $$3 ? $$2 : $$2.substring(0, $$3));
            return Optional.empty();
        });
        return $$1.toString();
    }

    public List<wz> c();

    @Nullable
    default public String d() {
        xa xa2 = this.b();
        if (xa2 instanceof yg) {
            yg $$0 = (yg)xa2;
            if (this.c().isEmpty() && this.a().g()) {
                return $$0.b();
            }
        }
        return null;
    }

    default public xn e() {
        return xn.a(this.b());
    }

    default public xn f() {
        return new xn(this.b(), new ArrayList<wz>(this.c()), this.a());
    }

    public aya g();

    @Override
    default public <T> Optional<T> a(xe.b<T> $$0, xw $$1) {
        xw $$2 = this.a().a($$1);
        Optional<T> $$3 = this.b().a($$0, $$2);
        if ($$3.isPresent()) {
            return $$3;
        }
        for (wz $$4 : this.c()) {
            Optional<T> $$5 = $$4.a($$0, $$2);
            if (!$$5.isPresent()) continue;
            return $$5;
        }
        return Optional.empty();
    }

    @Override
    default public <T> Optional<T> a(xe.a<T> $$0) {
        Optional<T> $$1 = this.b().a($$0);
        if ($$1.isPresent()) {
            return $$1;
        }
        for (wz $$2 : this.c()) {
            Optional<T> $$3 = $$2.a($$0);
            if (!$$3.isPresent()) continue;
            return $$3;
        }
        return Optional.empty();
    }

    default public List<wz> h() {
        return this.a(xw.a);
    }

    default public List<wz> a(xw $$0) {
        ArrayList $$12 = Lists.newArrayList();
        this.a(($$1, $$2) -> {
            if (!$$2.isEmpty()) {
                $$12.add(wz.b($$2).c($$1));
            }
            return Optional.empty();
        }, $$0);
        return $$12;
    }

    default public boolean a(wz $$0) {
        List<wz> $$2;
        if (this.equals($$0)) {
            return true;
        }
        List<wz> $$1 = this.h();
        return Collections.indexOfSubList($$1, $$2 = $$0.a(this.a())) != -1;
    }

    public static wz a(@Nullable String $$0) {
        return $$0 != null ? wz.b($$0) : wy.a;
    }

    public static xn b(String $$0) {
        return xn.a(yg.a($$0));
    }

    public static xn c(String $$0) {
        return xn.a(new yk($$0, null, yk.a));
    }

    public static xn a(String $$0, Object ... $$1) {
        return xn.a(new yk($$0, null, $$1));
    }

    public static xn b(String $$0, Object ... $$1) {
        for (int $$2 = 0; $$2 < $$1.length; ++$$2) {
            Object $$3 = $$1[$$2];
            if (yk.a($$3) || $$3 instanceof wz) continue;
            $$1[$$2] = String.valueOf($$3);
        }
        return wz.a($$0, $$1);
    }

    public static xn a(String $$0, @Nullable String $$1) {
        return xn.a(new yk($$0, $$1, yk.a));
    }

    public static xn a(String $$0, @Nullable String $$1, Object ... $$2) {
        return xn.a(new yk($$0, $$1, $$2));
    }

    public static xn i() {
        return xn.a(yg.c);
    }

    public static xn d(String $$0) {
        return xn.a(new yd($$0));
    }

    public static xn a(String $$0, boolean $$1, Optional<wz> $$2, yb $$3) {
        return xn.a(new yf($$0, $$1, $$2, $$3));
    }

    public static xn b(String $$0, String $$1) {
        return xn.a(new yh($$0, $$1));
    }

    public static xn a(String $$0, Optional<wz> $$1) {
        return xn.a(new yi($$0, $$1));
    }

    public static wz a(Date $$0) {
        return wz.b($$0.toString());
    }

    public static wz a(Message $$0) {
        wz wz2;
        if ($$0 instanceof wz) {
            wz $$1 = (wz)$$0;
            wz2 = $$1;
        } else {
            wz2 = wz.b($$0.getString());
        }
        return wz2;
    }

    public static wz a(UUID $$0) {
        return wz.b($$0.toString());
    }

    public static wz a(akr $$0) {
        return wz.b($$0.toString());
    }

    public static wz a(dcd $$0) {
        return wz.b($$0.toString());
    }

    public static wz a(URI $$0) {
        return wz.b($$0.toString());
    }

    public static class b
    implements JsonDeserializer<xn>,
    JsonSerializer<wz> {
        private final jo.a a;

        public b(jo.a $$0) {
            this.a = $$0;
        }

        public xn a(JsonElement $$0, Type $$1, JsonDeserializationContext $$2) throws JsonParseException {
            return wz$a.b($$0, this.a);
        }

        public JsonElement a(wz $$0, Type $$1, JsonSerializationContext $$2) {
            return wz$a.b($$0, this.a);
        }

        public /* synthetic */ JsonElement serialize(Object object, Type type, JsonSerializationContext jsonSerializationContext) {
            return this.a((wz)object, type, jsonSerializationContext);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }

    public static class a {
        private static final Gson a = new GsonBuilder().disableHtmlEscaping().create();

        private a() {
        }

        static xn b(JsonElement $$0, jo.a $$1) {
            return (xn)xb.a.parse($$1.a(JsonOps.INSTANCE), (Object)$$0).getOrThrow(JsonParseException::new);
        }

        static JsonElement b(wz $$0, jo.a $$1) {
            return (JsonElement)xb.a.encodeStart($$1.a(JsonOps.INSTANCE), (Object)$$0).getOrThrow(JsonParseException::new);
        }

        public static String a(wz $$0, jo.a $$1) {
            return a.toJson(wz$a.b($$0, $$1));
        }

        @Nullable
        public static xn a(String $$0, jo.a $$1) {
            JsonElement $$2 = JsonParser.parseString((String)$$0);
            if ($$2 == null) {
                return null;
            }
            return wz$a.b($$2, $$1);
        }

        @Nullable
        public static xn a(@Nullable JsonElement $$0, jo.a $$1) {
            if ($$0 == null) {
                return null;
            }
            return wz$a.b($$0, $$1);
        }

        @Nullable
        public static xn b(String $$0, jo.a $$1) {
            JsonReader $$2 = new JsonReader((Reader)new StringReader($$0));
            $$2.setLenient(true);
            JsonElement $$3 = JsonParser.parseReader((JsonReader)$$2);
            if ($$3 == null) {
                return null;
            }
            return wz$a.b($$3, $$1);
        }
    }
}

