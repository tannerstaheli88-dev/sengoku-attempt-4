/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.util.Collection;
import java.util.Map;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class ale
extends aui {
    private static final Logger a = LogUtils.getLogger();
    private static final Gson b = new GsonBuilder().create();
    private Map<akr, ag> c = Map.of();
    private al d = new al();
    private final jo.a e;

    public ale(jo.a $$0) {
        super(b, lu.c(lu.bf));
        this.e = $$0;
    }

    @Override
    protected void a(Map<akr, JsonElement> $$0, aue $$1, bnf $$22) {
        akp $$32 = this.e.a(JsonOps.INSTANCE);
        ImmutableMap.Builder $$4 = ImmutableMap.builder();
        $$0.forEach(($$2, $$3) -> {
            try {
                af $$4 = (af)af.a.parse((DynamicOps)$$32, $$3).getOrThrow(JsonParseException::new);
                this.a((akr)$$2, $$4);
                $$4.put($$2, (Object)new ag((akr)$$2, $$4));
            }
            catch (Exception $$5) {
                a.error("Parsing error loading custom advancement {}: {}", $$2, (Object)$$5.getMessage());
            }
        });
        this.c = $$4.buildOrThrow();
        al $$5 = new al();
        $$5.a(this.c.values());
        for (ah $$6 : $$5.b()) {
            if (!$$6.b().b().c().isPresent()) continue;
            at.a($$6);
        }
        this.d = $$5;
    }

    private void a(akr $$0, af $$12) {
        ayu.a $$2 = new ayu.a();
        $$12.a($$2, this.e.b());
        $$2.b().ifPresent($$1 -> a.warn("Found validation problems in advancement {}: \n{}", (Object)$$0, $$1));
    }

    @Nullable
    public ag a(akr $$0) {
        return this.c.get($$0);
    }

    public al a() {
        return this.d;
    }

    public Collection<ag> b() {
        return this.c.values();
    }
}

