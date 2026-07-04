/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  javax.annotation.Nullable
 */
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Type;
import java.lang.runtime.ObjectMethods;
import javax.annotation.Nullable;

public final class gfy
extends Record {
    @Nullable
    private final ji b;
    private final int c;
    private final String d;
    private final gga e;
    public static final int a = -1;

    public gfy(@Nullable ji $$0, int $$1, String $$2, gga $$3) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{gfy.class, "cullForDirection;tintIndex;texture;uv", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{gfy.class, "cullForDirection;tintIndex;texture;uv", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{gfy.class, "cullForDirection;tintIndex;texture;uv", "b", "c", "d", "e"}, this, $$0);
    }

    @Nullable
    public ji a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public gga d() {
        return this.e;
    }

    protected static class a
    implements JsonDeserializer<gfy> {
        private static final int a = -1;

        protected a() {
        }

        public gfy a(JsonElement $$0, Type $$1, JsonDeserializationContext $$2) throws JsonParseException {
            JsonObject $$3 = $$0.getAsJsonObject();
            ji $$4 = this.c($$3);
            int $$5 = this.a($$3);
            String $$6 = this.b($$3);
            gga $$7 = (gga)$$2.deserialize((JsonElement)$$3, gga.class);
            return new gfy($$4, $$5, $$6, $$7);
        }

        protected int a(JsonObject $$0) {
            return aye.a($$0, "tintindex", -1);
        }

        private String b(JsonObject $$0) {
            return aye.i($$0, "texture");
        }

        @Nullable
        private ji c(JsonObject $$0) {
            String $$1 = aye.a($$0, "cullface", "");
            return ji.a($$1);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }
}

