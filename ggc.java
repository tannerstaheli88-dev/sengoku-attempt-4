/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public class ggc {
    private final Map<String, ggj> a = Maps.newLinkedHashMap();
    private ggo b;

    public static ggc a(a $$0, Reader $$1) {
        return aye.a($$0.a, $$1, ggc.class);
    }

    public static ggc a(a $$0, JsonElement $$1) {
        return (ggc)$$0.a.fromJson($$1, ggc.class);
    }

    public ggc(Map<String, ggj> $$0, ggo $$1) {
        this.b = $$1;
        this.a.putAll($$0);
    }

    public ggc(List<ggc> $$0) {
        ggc $$1 = null;
        for (ggc $$2 : $$0) {
            if ($$2.c()) {
                this.a.clear();
                $$1 = $$2;
            }
            this.a.putAll($$2.a);
        }
        if ($$1 != null) {
            this.b = $$1.b;
        }
    }

    @VisibleForTesting
    public boolean a(String $$0) {
        return this.a.get($$0) != null;
    }

    @VisibleForTesting
    public ggj b(String $$0) {
        ggj $$1 = this.a.get($$0);
        if ($$1 == null) {
            throw new c();
        }
        return $$1;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 instanceof ggc) {
            ggc $$1 = (ggc)$$0;
            if (this.a.equals($$1.a)) {
                return this.c() ? this.b.equals($$1.b) : !$$1.c();
            }
        }
        return false;
    }

    public int hashCode() {
        return 31 * this.a.hashCode() + (this.c() ? this.b.hashCode() : 0);
    }

    public Map<String, ggj> a() {
        return this.a;
    }

    @VisibleForTesting
    public Set<ggj> b() {
        HashSet $$0 = Sets.newHashSet(this.a.values());
        if (this.c()) {
            $$0.addAll(this.b.b());
        }
        return $$0;
    }

    public boolean c() {
        return this.b != null;
    }

    public ggo d() {
        return this.b;
    }

    public static final class a {
        protected final Gson a = new GsonBuilder().registerTypeAdapter(ggc.class, (Object)new b()).registerTypeAdapter(ggk.class, (Object)new ggk.a()).registerTypeAdapter(ggj.class, (Object)new ggj.a()).registerTypeAdapter(ggo.class, (Object)new ggo.a(this)).registerTypeAdapter(ggq.class, (Object)new ggq.a()).create();
        private dtd<dfy, dtc> b;

        public dtd<dfy, dtc> a() {
            return this.b;
        }

        public void a(dtd<dfy, dtc> $$0) {
            this.b = $$0;
        }
    }

    protected class c
    extends RuntimeException {
        protected c() {
        }
    }

    public static class b
    implements JsonDeserializer<ggc> {
        public ggc a(JsonElement $$0, Type $$1, JsonDeserializationContext $$2) throws JsonParseException {
            JsonObject $$3 = $$0.getAsJsonObject();
            Map<String, ggj> $$4 = this.a($$2, $$3);
            ggo $$5 = this.b($$2, $$3);
            if ($$4.isEmpty() && ($$5 == null || $$5.b().isEmpty())) {
                throw new JsonParseException("Neither 'variants' nor 'multipart' found");
            }
            return new ggc($$4, $$5);
        }

        protected Map<String, ggj> a(JsonDeserializationContext $$0, JsonObject $$1) {
            HashMap $$2 = Maps.newHashMap();
            if ($$1.has("variants")) {
                JsonObject $$3 = aye.u($$1, "variants");
                for (Map.Entry $$4 : $$3.entrySet()) {
                    $$2.put((String)$$4.getKey(), (ggj)$$0.deserialize((JsonElement)$$4.getValue(), ggj.class));
                }
            }
            return $$2;
        }

        @Nullable
        protected ggo b(JsonDeserializationContext $$0, JsonObject $$1) {
            if (!$$1.has("multipart")) {
                return null;
            }
            JsonArray $$2 = aye.v($$1, "multipart");
            return (ggo)$$0.deserialize((JsonElement)$$2, ggo.class);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }
}

