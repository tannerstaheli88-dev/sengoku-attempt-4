/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class eho
extends ehm {
    public static final MapCodec<eho> a = RecordCodecBuilder.mapCodec($$02 -> eho.a($$02).and($$02.group((App)bpw.e.fieldOf("extra_branch_steps").forGetter($$0 -> $$0.b), (App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("place_branch_per_log_probability").forGetter($$0 -> Float.valueOf($$0.h)), (App)bpw.d.fieldOf("extra_branch_length").forGetter($$0 -> $$0.i), (App)kb.a(lu.f).fieldOf("can_grow_through").forGetter($$0 -> $$0.j))).apply((Applicative)$$02, eho::new));
    private final bpw b;
    private final float h;
    private final bpw i;
    private final jq<dfy> j;

    public eho(int $$0, int $$1, int $$2, bpw $$3, float $$4, bpw $$5, jq<dfy> $$6) {
        super($$0, $$1, $$2);
        this.b = $$3;
        this.h = $$4;
        this.i = $$5;
        this.j = $$6;
    }

    @Override
    protected ehn<?> a() {
        return ehn.h;
    }

    @Override
    public List<efu.a> a(ddc $$0, BiConsumer<jd, dtc> $$1, ayw $$2, int $$3, jd $$4, efe $$5) {
        ArrayList $$6 = Lists.newArrayList();
        jd.a $$7 = new jd.a();
        for (int $$8 = 0; $$8 < $$3; ++$$8) {
            int $$9 = $$4.v() + $$8;
            if (this.b($$0, $$1, $$2, $$7.d($$4.u(), $$9, $$4.w()), $$5) && $$8 < $$3 - 1 && $$2.i() < this.h) {
                ji $$10 = ji.c.a.a($$2);
                int $$11 = this.i.a($$2);
                int $$12 = Math.max(0, $$11 - this.i.a($$2) - 1);
                int $$13 = this.b.a($$2);
                this.a($$0, $$1, $$2, $$3, $$5, $$6, $$7, $$9, $$10, $$12, $$13);
            }
            if ($$8 != $$3 - 1) continue;
            $$6.add(new efu.a($$7.d($$4.u(), $$9 + 1, $$4.w()), 0, false));
        }
        return $$6;
    }

    private void a(ddc $$0, BiConsumer<jd, dtc> $$1, ayw $$2, int $$3, efe $$4, List<efu.a> $$5, jd.a $$6, int $$7, ji $$8, int $$9, int $$10) {
        int $$11 = $$7 + $$9;
        int $$12 = $$6.u();
        int $$13 = $$6.w();
        for (int $$14 = $$9; $$14 < $$3 && $$10 > 0; ++$$14, --$$10) {
            if ($$14 < 1) continue;
            int $$15 = $$7 + $$14;
            $$11 = $$15;
            if (this.b($$0, $$1, $$2, $$6.d($$12 += $$8.j(), $$15, $$13 += $$8.l()), $$4)) {
                ++$$11;
            }
            $$5.add(new efu.a($$6.j(), 0, false));
        }
        if ($$11 - $$7 > 1) {
            jd $$16 = new jd($$12, $$11, $$13);
            $$5.add(new efu.a($$16, 0, false));
            $$5.add(new efu.a($$16.c(2), 0, false));
        }
    }

    @Override
    protected boolean a(ddc $$02, jd $$1) {
        return super.a($$02, $$1) || $$02.a($$1, (dtc $$0) -> $$0.a(this.j));
    }
}

