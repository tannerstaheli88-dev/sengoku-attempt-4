/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonIOException
 *  com.google.gson.JsonParseException
 *  com.google.gson.internal.Streams
 *  com.google.gson.stream.JsonReader
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class akz {
    private static final Logger a = LogUtils.getLogger();
    private static final Gson b = new GsonBuilder().setPrettyPrinting().create();
    private final aur c;
    private final Path d;
    private al e;
    private final Map<ag, ai> f = new LinkedHashMap<ag, ai>();
    private final Set<ag> g = new HashSet<ag>();
    private final Set<ag> h = new HashSet<ag>();
    private final Set<ah> i = new HashSet<ah>();
    private aqv j;
    @Nullable
    private ag k;
    private boolean l = true;
    private final Codec<a> m;

    public akz(DataFixer $$0, aur $$1, ale $$2, Path $$3, aqv $$4) {
        this.c = $$1;
        this.d = $$3;
        this.j = $$4;
        this.e = $$2.a();
        int $$5 = 1343;
        this.m = azw.p.a(akz$a.a, $$0, 1343);
        this.d($$2);
    }

    public void a(aqv $$0) {
        this.j = $$0;
    }

    public void a() {
        for (aq aq2 : lt.an) {
            aq2.a(this);
        }
    }

    public void a(ale $$0) {
        this.a();
        this.f.clear();
        this.g.clear();
        this.i.clear();
        this.h.clear();
        this.l = true;
        this.k = null;
        this.e = $$0.a();
        this.d($$0);
    }

    private void b(ale $$0) {
        for (ag $$1 : $$0.b()) {
            this.d($$1);
        }
    }

    private void c(ale $$0) {
        for (ag $$1 : $$0.b()) {
            af $$2 = $$1.b();
            if (!$$2.e().isEmpty()) continue;
            this.a($$1, "");
            $$2.d().a(this.j);
        }
    }

    private void d(ale $$0) {
        if (Files.isRegularFile(this.d, new LinkOption[0])) {
            try (JsonReader $$1 = new JsonReader((Reader)Files.newBufferedReader(this.d, StandardCharsets.UTF_8));){
                $$1.setLenient(false);
                JsonElement $$2 = Streams.parse((JsonReader)$$1);
                a $$3 = (a)this.m.parse((DynamicOps)JsonOps.INSTANCE, (Object)$$2).getOrThrow(JsonParseException::new);
                this.a($$0, $$3);
            }
            catch (JsonIOException | IOException $$4) {
                a.error("Couldn't access player advancements in {}", (Object)this.d, (Object)$$4);
            }
            catch (JsonParseException $$5) {
                a.error("Couldn't parse player advancements in {}", (Object)this.d, (Object)$$5);
            }
        }
        this.c($$0);
        this.b($$0);
    }

    public void b() {
        JsonElement $$0 = (JsonElement)this.m.encodeStart((DynamicOps)JsonOps.INSTANCE, (Object)this.c()).getOrThrow();
        try {
            v.c(this.d.getParent());
            try (BufferedWriter $$1 = Files.newBufferedWriter(this.d, StandardCharsets.UTF_8, new OpenOption[0]);){
                b.toJson($$0, b.newJsonWriter((Writer)$$1));
            }
        }
        catch (JsonIOException | IOException $$2) {
            a.error("Couldn't save player advancements to {}", (Object)this.d, (Object)$$2);
        }
    }

    private void a(ale $$0, a $$12) {
        $$12.a((akr $$1, ai $$2) -> {
            ag $$3 = $$0.a((akr)$$1);
            if ($$3 == null) {
                a.warn("Ignored advancement '{}' in progress file {} - it doesn't exist anymore?", $$1, (Object)this.d);
                return;
            }
            this.a($$3, (ai)$$2);
            this.h.add($$3);
            this.c($$3);
        });
    }

    private a c() {
        LinkedHashMap<akr, ai> $$0 = new LinkedHashMap<akr, ai>();
        this.f.forEach(($$1, $$2) -> {
            if ($$2.b()) {
                $$0.put($$1.a(), (ai)$$2);
            }
        });
        return new a($$0);
    }

    public boolean a(ag $$0, String $$12) {
        boolean $$2 = false;
        ai $$3 = this.b($$0);
        boolean $$4 = $$3.a();
        if ($$3.a($$12)) {
            this.e($$0);
            this.h.add($$0);
            $$2 = true;
            if (!$$4 && $$3.a()) {
                $$0.b().d().a(this.j);
                $$0.b().c().ifPresent($$1 -> {
                    if ($$1.i() && this.j.dO().ab().b(dcs.A)) {
                        this.c.a($$1.e().a($$0, this.j), false);
                    }
                });
            }
        }
        if (!$$4 && $$3.a()) {
            this.c($$0);
        }
        return $$2;
    }

    public boolean b(ag $$0, String $$1) {
        boolean $$2 = false;
        ai $$3 = this.b($$0);
        boolean $$4 = $$3.a();
        if ($$3.b($$1)) {
            this.d($$0);
            this.h.add($$0);
            $$2 = true;
        }
        if ($$4 && !$$3.a()) {
            this.c($$0);
        }
        return $$2;
    }

    private void c(ag $$0) {
        ah $$1 = this.e.a($$0);
        if ($$1 != null) {
            this.i.add($$1.d());
        }
    }

    private void d(ag $$0) {
        ai $$1 = this.b($$0);
        if ($$1.a()) {
            return;
        }
        for (Map.Entry<String, ao<?>> $$2 : $$0.b().e().entrySet()) {
            ap $$3 = $$1.c($$2.getKey());
            if ($$3 == null || $$3.a()) continue;
            this.a($$0, $$2.getKey(), $$2.getValue());
        }
    }

    private <T extends ar> void a(ag $$0, String $$1, ao<T> $$2) {
        $$2.a().a(this, new aq.a<T>($$2.b(), $$0, $$1));
    }

    private void e(ag $$0) {
        ai $$1 = this.b($$0);
        for (Map.Entry<String, ao<?>> $$2 : $$0.b().e().entrySet()) {
            ap $$3 = $$1.c($$2.getKey());
            if ($$3 == null || !$$3.a() && !$$1.a()) continue;
            this.b($$0, $$2.getKey(), $$2.getValue());
        }
    }

    private <T extends ar> void b(ag $$0, String $$1, ao<T> $$2) {
        $$2.a().b(this, new aq.a<T>($$2.b(), $$0, $$1));
    }

    public void b(aqv $$0) {
        if (this.l || !this.i.isEmpty() || !this.h.isEmpty()) {
            HashMap<akr, ai> $$1 = new HashMap<akr, ai>();
            HashSet<ag> $$2 = new HashSet<ag>();
            HashSet<akr> $$3 = new HashSet<akr>();
            for (ah $$4 : this.i) {
                this.a($$4, $$2, $$3);
            }
            this.i.clear();
            for (ag $$5 : this.h) {
                if (!this.g.contains($$5)) continue;
                $$1.put($$5.a(), this.f.get($$5));
            }
            this.h.clear();
            if (!($$1.isEmpty() && $$2.isEmpty() && $$3.isEmpty())) {
                $$0.c.b(new afz(this.l, $$2, $$3, $$1));
            }
        }
        this.l = false;
    }

    public void a(@Nullable ag $$0) {
        ag $$1 = this.k;
        this.k = $$0 != null && $$0.b().a() && $$0.b().c().isPresent() ? $$0 : null;
        if ($$1 != this.k) {
            this.j.c.b(new ael(this.k == null ? null : this.k.a()));
        }
    }

    public ai b(ag $$0) {
        ai $$1 = this.f.get($$0);
        if ($$1 == null) {
            $$1 = new ai();
            this.a($$0, $$1);
        }
        return $$1;
    }

    private void a(ag $$0, ai $$1) {
        $$1.a($$0.b().f());
        this.f.put($$0, $$1);
    }

    private void a(ah $$02, Set<ag> $$1, Set<akr> $$22) {
        alq.a($$02, (ah $$0) -> this.b($$0.b()).a(), (ah $$2, boolean $$3) -> {
            ag $$4 = $$2.b();
            if ($$3) {
                if (this.g.add($$4)) {
                    $$1.add($$4);
                    if (this.f.containsKey($$4)) {
                        this.h.add($$4);
                    }
                }
            } else if (this.g.remove($$4)) {
                $$22.add($$4.a());
            }
        });
    }

    static final class a
    extends Record {
        private final Map<akr, ai> b;
        public static final Codec<a> a = Codec.unboundedMap(akr.a, ai.a).xmap(a::new, a::a);

        a(Map<akr, ai> $$0) {
            this.b = $$0;
        }

        public void a(BiConsumer<akr, ai> $$0) {
            this.b.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach($$1 -> $$0.accept((akr)$$1.getKey(), (ai)$$1.getValue()));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "map", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "map", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "map", "b"}, this, $$0);
        }

        public Map<akr, ai> a() {
            return this.b;
        }
    }
}

