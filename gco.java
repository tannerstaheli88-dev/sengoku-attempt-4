/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Streams
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonObject
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Streams;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;

public class gco {
    private final List<akr> a;

    private gco(List<akr> $$0) {
        this.a = $$0;
    }

    public List<akr> a() {
        return this.a;
    }

    public static gco a(JsonObject $$02) {
        JsonArray $$1 = aye.a($$02, "textures", null);
        if ($$1 == null) {
            return new gco(List.of());
        }
        List $$2 = (List)Streams.stream((Iterable)$$1).map($$0 -> aye.a($$0, "texture")).map(akr::a).collect(ImmutableList.toImmutableList());
        return new gco($$2);
    }
}

