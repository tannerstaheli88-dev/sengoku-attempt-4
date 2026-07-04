/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class csc {
    private static final Codec<csc> e = aw.a.flatComapMap($$0 -> new csc(List.of($$0), true), $$0 -> DataResult.error(() -> "Cannot encode"));
    private static final Codec<csc> f = RecordCodecBuilder.create($$02 -> $$02.group((App)axw.a(aw.a.listOf()).fieldOf("predicates").forGetter($$0 -> $$0.h), (App)Codec.BOOL.optionalFieldOf("show_in_tooltip", (Object)true).forGetter(csc::a)).apply((Applicative)$$02, csc::new));
    public static final Codec<csc> a = Codec.withAlternative(f, e);
    public static final yx<wk, csc> b = yx.a(aw.b.a(yv.a()), $$0 -> $$0.h, yv.b, csc::a, csc::new);
    public static final wz c = wz.c("item.canBreak").a(n.h);
    public static final wz d = wz.c("item.canPlace").a(n.h);
    private static final wz g = wz.c("item.canUse.unknown").a(n.h);
    private final List<aw> h;
    private final boolean i;
    private final List<wz> j;
    @Nullable
    private dtg k;
    private boolean l;
    private boolean m;

    private csc(List<aw> $$0, boolean $$1, List<wz> $$2) {
        this.h = $$0;
        this.i = $$1;
        this.j = $$2;
    }

    public csc(List<aw> $$0, boolean $$1) {
        this.h = $$0;
        this.i = $$1;
        this.j = csc.a($$0);
    }

    private static boolean a(dtg $$0, @Nullable dtg $$1, boolean $$2) {
        if ($$1 == null || $$0.a() != $$1.a()) {
            return false;
        }
        if (!$$2) {
            return true;
        }
        if ($$0.b() == null && $$1.b() == null) {
            return true;
        }
        if ($$0.b() == null || $$1.b() == null) {
            return false;
        }
        ka $$3 = $$0.c().H_();
        return Objects.equals($$0.b().c($$3), $$1.b().c($$3));
    }

    public boolean a(dtg $$0) {
        if (csc.a($$0, this.k, this.m)) {
            return this.l;
        }
        this.k = $$0;
        this.m = false;
        for (aw $$1 : this.h) {
            if (!$$1.a($$0)) continue;
            this.m |= $$1.a();
            this.l = true;
            return true;
        }
        this.l = false;
        return false;
    }

    public void a(Consumer<wz> $$0) {
        this.j.forEach($$0);
    }

    public csc a(boolean $$0) {
        return new csc(this.h, $$0, this.j);
    }

    private static List<wz> a(List<aw> $$02) {
        for (aw $$1 : $$02) {
            if (!$$1.b().isEmpty()) continue;
            return List.of(g);
        }
        return $$02.stream().flatMap($$0 -> $$0.b().orElseThrow().a()).distinct().map($$0 -> ((dfy)$$0.a()).f().a(n.i)).toList();
    }

    public boolean a() {
        return this.i;
    }

    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if ($$0 instanceof csc) {
            csc $$1 = (csc)$$0;
            return this.h.equals($$1.h) && this.i == $$1.i;
        }
        return false;
    }

    public int hashCode() {
        return this.h.hashCode() * 31 + (this.i ? 1 : 0);
    }

    public String toString() {
        return "AdventureModePredicate{predicates=" + String.valueOf(this.h) + ", showInTooltip=" + this.i + "}";
    }
}

