/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Comparators
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.longs.LongOpenHashSet
 *  it.unimi.dsi.fastutil.longs.LongSet
 *  org.slf4j.Logger
 */
import com.google.common.collect.Comparators;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.lang.invoke.LambdaMetafactory;
import java.util.Comparator;
import java.util.List;
import java.util.function.LongFunction;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import org.slf4j.Logger;

public class arq {
    private static final Logger c = LogUtils.getLogger();
    public static final float a = 0.01f;
    public static final float b = 64.0f;
    private static final float d = 9.0f;
    private static final int e = 10;
    private final LongSet f = new LongOpenHashSet();
    private final boolean g;
    private float h = 9.0f;
    private float i;
    private int j;
    private int k = 1;

    public arq(boolean $$0) {
        this.g = $$0;
    }

    public void a(dvi $$0) {
        this.f.add($$0.f().a());
    }

    public void a(aqv $$0, dcd $$1) {
        if (!this.f.remove($$1.a()) && $$0.bE()) {
            $$0.c.b(new ada($$1));
        }
    }

    public void a(aqv $$0) {
        if (this.j >= this.k) {
            return;
        }
        float $$1 = Math.max(1.0f, this.h);
        this.i = Math.min(this.i + this.h, $$1);
        if (this.i < 1.0f) {
            return;
        }
        if (this.f.isEmpty()) {
            return;
        }
        aqu $$2 = $$0.A();
        aqb $$3 = $$2.l().a;
        List<dvi> $$4 = this.a($$3, $$0.dq());
        if ($$4.isEmpty()) {
            return;
        }
        aru $$5 = $$0.c;
        ++this.j;
        $$5.b(acj.a);
        for (dvi $$6 : $$4) {
            arq.a($$5, $$2, $$6);
        }
        $$5.b(new aci($$4.size()));
        this.i -= (float)$$4.size();
    }

    private static void a(aru $$0, aqu $$1, dvi $$2) {
        $$0.b(new adg($$2, $$1.y_(), null, null));
        dcd $$3 = $$2.f();
        agf.a($$1, $$3);
    }

    /*
     * Unable to fully structure code
     */
    private List<dvi> a(aqb $$0, dcd $$1) {
        $$2 = ayo.d(this.i);
        if (this.g) ** GOTO lbl7
        if (this.f.size() <= $$2) {
lbl7:
            // 2 sources

            $$3 = this.f.longStream().mapToObj((LongFunction<dvi>)LambdaMetafactory.metafactory(null, null, null, (J)Ljava/lang/Object;, e(long ), (J)Ldvi;)((aqb)$$0)).filter((Predicate<dvi>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, nonNull(java.lang.Object ), (Ldvi;)Z)()).sorted(Comparator.comparingInt((ToIntFunction<dvi>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)I, a(dcd dvi ), (Ldvi;)I)((dcd)$$1))).toList();
        } else {
            $$4 = ((List)this.f.stream().collect(Comparators.least((int)$$2, Comparator.comparingInt((ToIntFunction<Long>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)I, c(long ), (Ljava/lang/Long;)I)((dcd)$$1))))).stream().mapToLong((ToLongFunction<Long>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)J, longValue(), (Ljava/lang/Long;)J)()).mapToObj((LongFunction<dvi>)LambdaMetafactory.metafactory(null, null, null, (J)Ljava/lang/Object;, e(long ), (J)Ldvi;)((aqb)$$0)).filter((Predicate<dvi>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, nonNull(java.lang.Object ), (Ldvi;)Z)()).toList();
        }
        for (dvi $$5 : $$4) {
            this.f.remove($$5.f().a());
        }
        return $$4;
    }

    public void a(float $$0) {
        --this.j;
        float f2 = this.h = Double.isNaN($$0) ? 0.01f : ayo.a($$0, 0.01f, 64.0f);
        if (this.j == 0) {
            this.i = 1.0f;
        }
        this.k = 10;
    }

    public boolean a(long $$0) {
        return this.f.contains($$0);
    }

    private static /* synthetic */ int a(dcd $$0, dvi $$1) {
        return $$0.b($$1.f());
    }
}

