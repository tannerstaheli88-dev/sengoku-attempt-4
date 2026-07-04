/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class grt
implements auf {
    private static final Logger a = LogUtils.getLogger();
    private static final grs b = new grs("US", "English", false);
    private Map<String, grs> c = ImmutableMap.of((Object)"en_us", (Object)b);
    private String d;
    private final Consumer<grp> e;

    public grt(String $$0, Consumer<grp> $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    private static Map<String, grs> a(Stream<asq> $$0) {
        HashMap $$12 = Maps.newHashMap();
        $$0.forEach($$1 -> {
            try {
                gsf $$2 = $$1.a(gsf.c);
                if ($$2 != null) {
                    $$2.a().forEach($$12::putIfAbsent);
                }
            }
            catch (IOException | RuntimeException $$3) {
                a.warn("Unable to parse language metadata section of resourcepack: {}", (Object)$$1.b(), (Object)$$3);
            }
        });
        return ImmutableMap.copyOf((Map)$$12);
    }

    @Override
    public void a(aue $$0) {
        grs $$3;
        this.c = grt.a($$0.b());
        ArrayList<String> $$1 = new ArrayList<String>(2);
        boolean $$2 = b.d();
        $$1.add("en_us");
        if (!this.d.equals("en_us") && ($$3 = this.c.get(this.d)) != null) {
            $$1.add(this.d);
            $$2 = $$3.d();
        }
        grp $$4 = grp.a($$0, $$1, $$2);
        grr.a($$4);
        tw.a($$4);
        this.e.accept($$4);
    }

    public void a(String $$0) {
        this.d = $$0;
    }

    public String a() {
        return this.d;
    }

    public SortedMap<String, grs> b() {
        return new TreeMap<String, grs>(this.c);
    }

    @Nullable
    public grs b(String $$0) {
        return this.c.get($$0);
    }
}

