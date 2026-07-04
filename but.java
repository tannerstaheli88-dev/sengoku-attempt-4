/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectOpenHashSet
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Multimap;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class but {
    private static final Logger a = LogUtils.getLogger();
    private final Map<jm<bur>, bus> b = new Object2ObjectOpenHashMap();
    private final Set<bus> c = new ObjectOpenHashSet();
    private final Set<bus> d = new ObjectOpenHashSet();
    private final buv e;

    public but(buv $$0) {
        this.e = $$0;
    }

    private void a(bus $$0) {
        this.d.add($$0);
        if ($$0.a().a().b()) {
            this.c.add($$0);
        }
    }

    public Set<bus> a() {
        return this.c;
    }

    public Set<bus> b() {
        return this.d;
    }

    public Collection<bus> c() {
        return this.b.values().stream().filter($$0 -> $$0.a().a().b()).collect(Collectors.toList());
    }

    @Nullable
    public bus a(jm<bur> $$02) {
        return this.b.computeIfAbsent($$02, $$0 -> this.e.a(this::a, (jm<bur>)$$0));
    }

    public boolean b(jm<bur> $$0) {
        return this.b.get($$0) != null || this.e.c($$0);
    }

    public boolean a(jm<bur> $$0, akr $$1) {
        bus $$2 = this.b.get($$0);
        return $$2 != null ? $$2.a($$1) != null : this.e.b($$0, $$1);
    }

    public double c(jm<bur> $$0) {
        bus $$1 = this.b.get($$0);
        return $$1 != null ? $$1.f() : this.e.a($$0);
    }

    public double d(jm<bur> $$0) {
        bus $$1 = this.b.get($$0);
        return $$1 != null ? $$1.b() : this.e.b($$0);
    }

    public double b(jm<bur> $$0, akr $$1) {
        bus $$2 = this.b.get($$0);
        return $$2 != null ? $$2.a($$1).c() : this.e.a($$0, $$1);
    }

    public void a(Multimap<jm<bur>, buu> $$02) {
        $$02.forEach(($$0, $$1) -> {
            bus $$2 = this.a((jm<bur>)$$0);
            if ($$2 != null) {
                $$2.c($$1.b());
                $$2.b((buu)$$1);
            }
        });
    }

    public void b(Multimap<jm<bur>, buu> $$02) {
        $$02.asMap().forEach(($$0, $$12) -> {
            bus $$2 = this.b.get($$0);
            if ($$2 != null) {
                $$12.forEach($$1 -> $$2.c($$1.b()));
            }
        });
    }

    public void a(but $$02) {
        $$02.b.values().forEach($$0 -> {
            bus $$1 = this.a($$0.a());
            if ($$1 != null) {
                $$1.a((bus)$$0);
            }
        });
    }

    public void b(but $$02) {
        $$02.b.values().forEach($$0 -> {
            bus $$1 = this.a($$0.a());
            if ($$1 != null) {
                $$1.a($$0.b());
            }
        });
    }

    public uh d() {
        uh $$0 = new uh();
        for (bus $$1 : this.b.values()) {
            $$0.add($$1.g());
        }
        return $$0;
    }

    public void a(uh $$0) {
        for (int $$12 = 0; $$12 < $$0.size(); ++$$12) {
            ub $$2 = $$0.a($$12);
            String $$3 = $$2.l("id");
            akr $$4 = akr.c($$3);
            if ($$4 != null) {
                ad.a(lt.s.c($$4), $$1 -> {
                    bus $$2 = this.a((jm<bur>)$$1);
                    if ($$2 != null) {
                        $$2.a($$2);
                    }
                }, () -> a.warn("Ignoring unknown attribute '{}'", (Object)$$4));
                continue;
            }
            a.warn("Ignoring malformed attribute '{}'", (Object)$$3);
        }
    }
}

