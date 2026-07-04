/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.function.Supplier;

public class nt
implements nr {
    private final dfy a;
    private final List<b> b = Lists.newArrayList();

    private nt(dfy $$0) {
        this.a = $$0;
    }

    @Override
    public dfy a() {
        return this.a;
    }

    public static nt a(dfy $$0) {
        return new nt($$0);
    }

    public nt a(List<nx> $$0) {
        this.b.add(new b($$0));
        return this;
    }

    public nt a(nx $$0) {
        return this.a((List<nx>)ImmutableList.of((Object)$$0));
    }

    public nt a(ns $$0, List<nx> $$1) {
        this.b.add(new a($$0, $$1));
        return this;
    }

    public nt a(ns $$0, nx ... $$1) {
        return this.a($$0, (List<nx>)ImmutableList.copyOf((Object[])$$1));
    }

    public nt a(ns $$0, nx $$1) {
        return this.a($$0, (List<nx>)ImmutableList.of((Object)$$1));
    }

    public JsonElement b() {
        dtd<dfy, dtc> $$0 = this.a.l();
        this.b.forEach($$1 -> $$1.a($$0));
        JsonArray $$12 = new JsonArray();
        this.b.stream().map(b::a).forEach(arg_0 -> ((JsonArray)$$12).add(arg_0));
        JsonObject $$2 = new JsonObject();
        $$2.add("multipart", (JsonElement)$$12);
        return $$2;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.b();
    }

    static class b
    implements Supplier<JsonElement> {
        private final List<nx> a;

        b(List<nx> $$0) {
            this.a = $$0;
        }

        public void a(dtd<?, ?> $$0) {
        }

        public void a(JsonObject $$0) {
        }

        public JsonElement a() {
            JsonObject $$0 = new JsonObject();
            this.a($$0);
            $$0.add("apply", nx.a(this.a));
            return $$0;
        }

        @Override
        public /* synthetic */ Object get() {
            return this.a();
        }
    }

    static class a
    extends b {
        private final ns a;

        a(ns $$0, List<nx> $$1) {
            super($$1);
            this.a = $$0;
        }

        @Override
        public void a(dtd<?, ?> $$0) {
            this.a.a($$0);
        }

        @Override
        public void a(JsonObject $$0) {
            $$0.add("when", (JsonElement)this.a.get());
        }
    }
}

