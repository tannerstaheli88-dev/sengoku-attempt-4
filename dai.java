/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class dai
implements cxy {
    public static final dai a = new dai((Object2IntOpenHashMap<jm<dac>>)new Object2IntOpenHashMap(), true);
    private static final Codec<Integer> d = Codec.intRange((int)0, (int)255);
    private static final Codec<Object2IntOpenHashMap<jm<dac>>> e = Codec.unboundedMap(dac.c, d).xmap(Object2IntOpenHashMap::new, Function.identity());
    private static final Codec<dai> f = RecordCodecBuilder.create($$02 -> $$02.group((App)e.fieldOf("levels").forGetter($$0 -> $$0.g), (App)Codec.BOOL.optionalFieldOf("show_in_tooltip", (Object)true).forGetter($$0 -> $$0.h)).apply((Applicative)$$02, dai::new));
    public static final Codec<dai> b = Codec.withAlternative(f, e, $$0 -> new dai((Object2IntOpenHashMap<jm<dac>>)$$0, true));
    public static final yx<wk, dai> c = yx.a(yv.a(Object2IntOpenHashMap::new, dac.d, yv.g), $$0 -> $$0.g, yv.b, $$0 -> $$0.h, dai::new);
    final Object2IntOpenHashMap<jm<dac>> g;
    final boolean h;

    dai(Object2IntOpenHashMap<jm<dac>> $$0, boolean $$1) {
        this.g = $$0;
        this.h = $$1;
        for (Object2IntMap.Entry $$2 : $$0.object2IntEntrySet()) {
            int $$3 = $$2.getIntValue();
            if ($$3 >= 0 && $$3 <= 255) continue;
            throw new IllegalArgumentException("Enchantment " + String.valueOf($$2.getKey()) + " has invalid level " + $$3);
        }
    }

    public int a(jm<dac> $$0) {
        return this.g.getInt($$0);
    }

    @Override
    public void a(cul.b $$0, Consumer<wz> $$1, cwm $$2) {
        if (!this.h) {
            return;
        }
        jo.a $$3 = $$0.a();
        jq<dac> $$4 = dai.a($$3, lu.aL, awh.a);
        for (jm jm2 : $$4) {
            int $$6 = this.g.getInt((Object)jm2);
            if ($$6 <= 0) continue;
            $$1.accept(dac.a((jm<dac>)jm2, $$6));
        }
        for (Object2IntMap.Entry entry : this.g.object2IntEntrySet()) {
            jm $$8 = (jm)entry.getKey();
            if ($$4.a($$8)) continue;
            $$1.accept(dac.a((jm<dac>)((jm)entry.getKey()), entry.getIntValue()));
        }
    }

    private static <T> jq<T> a(@Nullable jo.a $$0, akq<jz<T>> $$1, awu<T> $$2) {
        Optional<jq.c<T>> $$3;
        if ($$0 != null && ($$3 = $$0.b($$1).a($$2)).isPresent()) {
            return $$3.get();
        }
        return jq.a(new jm[0]);
    }

    public dai a(boolean $$0) {
        return new dai(this.g, $$0);
    }

    public Set<jm<dac>> a() {
        return Collections.unmodifiableSet(this.g.keySet());
    }

    public Set<Object2IntMap.Entry<jm<dac>>> b() {
        return Collections.unmodifiableSet(this.g.object2IntEntrySet());
    }

    public int c() {
        return this.g.size();
    }

    public boolean d() {
        return this.g.isEmpty();
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 instanceof dai) {
            dai $$1 = (dai)$$0;
            return this.h == $$1.h && this.g.equals($$1.g);
        }
        return false;
    }

    public int hashCode() {
        int $$0 = this.g.hashCode();
        $$0 = 31 * $$0 + (this.h ? 1 : 0);
        return $$0;
    }

    public String toString() {
        return "ItemEnchantments{enchantments=" + String.valueOf(this.g) + ", showInTooltip=" + this.h + "}";
    }

    public static class a {
        private final Object2IntOpenHashMap<jm<dac>> a = new Object2IntOpenHashMap();
        private final boolean b;

        public a(dai $$0) {
            this.a.putAll($$0.g);
            this.b = $$0.h;
        }

        public void a(jm<dac> $$0, int $$1) {
            if ($$1 <= 0) {
                this.a.removeInt($$0);
            } else {
                this.a.put($$0, Math.min($$1, 255));
            }
        }

        public void b(jm<dac> $$0, int $$1) {
            if ($$1 > 0) {
                this.a.merge($$0, Math.min($$1, 255), Integer::max);
            }
        }

        public void a(Predicate<jm<dac>> $$0) {
            this.a.keySet().removeIf($$0);
        }

        public int a(jm<dac> $$0) {
            return this.a.getOrDefault($$0, 0);
        }

        public Set<jm<dac>> a() {
            return this.a.keySet();
        }

        public dai b() {
            return new dai(this.a, this.b);
        }
    }
}

