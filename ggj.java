/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public class ggj
implements gsy {
    private final List<ggk> a;

    public ggj(List<ggk> $$0) {
        this.a = $$0;
    }

    public List<ggk> a() {
        return this.a;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 instanceof ggj) {
            ggj $$1 = (ggj)$$0;
            return this.a.equals($$1.a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public Collection<akr> f() {
        return this.a().stream().map(ggk::a).collect(Collectors.toSet());
    }

    @Override
    public void a(Function<akr, gsy> $$0) {
        this.a().stream().map(ggk::a).distinct().forEach($$1 -> ((gsy)$$0.apply((akr)$$1)).a($$0));
    }

    @Override
    @Nullable
    public gsm a(gsr $$0, Function<gsq, gql> $$1, gsv $$2) {
        if (this.a().isEmpty()) {
            return null;
        }
        gsz.a $$3 = new gsz.a();
        for (ggk $$4 : this.a()) {
            gsm $$5 = $$0.a($$4.a(), $$4);
            $$3.a($$5, $$4.d());
        }
        return $$3.a();
    }

    public static class a
    implements JsonDeserializer<ggj> {
        public ggj a(JsonElement $$0, Type $$1, JsonDeserializationContext $$2) throws JsonParseException {
            ArrayList $$3 = Lists.newArrayList();
            if ($$0.isJsonArray()) {
                JsonArray $$4 = $$0.getAsJsonArray();
                if ($$4.size() == 0) {
                    throw new JsonParseException("Empty variant array");
                }
                for (JsonElement $$5 : $$4) {
                    $$3.add((ggk)$$2.deserialize($$5, ggk.class));
                }
            } else {
                $$3.add((ggk)$$2.deserialize($$0, ggk.class));
            }
            return new ggj($$3);
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return this.a(jsonElement, type, jsonDeserializationContext);
        }
    }
}

