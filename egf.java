/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;

public class egf
extends egg {
    public static final int a = 8;
    public static final int b = 15;
    public static final MapCodec<egf> c = RecordCodecBuilder.mapCodec($$02 -> egf.a($$02).and((App)ege.a.fieldOf("mangrove_root_placement").forGetter($$0 -> $$0.h)).apply((Applicative)$$02, egf::new));
    private final ege h;

    public egf(bpw $$0, egj $$1, Optional<egd> $$2, ege $$3) {
        super($$0, $$1, $$2);
        this.h = $$3;
    }

    @Override
    public boolean a(ddc $$0, BiConsumer<jd, dtc> $$1, ayw $$2, jd $$3, jd $$4, efe $$5) {
        ArrayList $$6 = Lists.newArrayList();
        jd.a $$7 = $$3.k();
        while ($$7.v() < $$4.v()) {
            if (!this.a($$0, $$7)) {
                return false;
            }
            $$7.c(ji.b);
        }
        $$6.add($$4.e());
        for (ji $$8 : ji.c.a) {
            ArrayList $$10;
            jd $$9 = $$4.a($$8);
            if (!this.a($$0, $$2, $$9, $$8, $$4, $$10 = Lists.newArrayList(), 0)) {
                return false;
            }
            $$6.addAll($$10);
            $$6.add($$4.a($$8));
        }
        for (jd $$11 : $$6) {
            this.a($$0, $$1, $$2, $$11, $$5);
        }
        return true;
    }

    private boolean a(ddc $$0, ayw $$1, jd $$2, ji $$3, jd $$4, List<jd> $$5, int $$6) {
        int $$7 = this.h.e();
        if ($$6 == $$7 || $$5.size() > $$7) {
            return false;
        }
        List<jd> $$8 = this.a($$2, $$3, $$1, $$4);
        for (jd $$9 : $$8) {
            if (!this.a($$0, $$9)) continue;
            $$5.add($$9);
            if (this.a($$0, $$1, $$9, $$3, $$4, $$5, $$6 + 1)) continue;
            return false;
        }
        return true;
    }

    protected List<jd> a(jd $$0, ji $$1, ayw $$2, jd $$3) {
        jd $$4 = $$0.e();
        jd $$5 = $$0.a($$1);
        int $$6 = $$0.k($$3);
        int $$7 = this.h.d();
        float $$8 = this.h.f();
        if ($$6 > $$7 - 3 && $$6 <= $$7) {
            return $$2.i() < $$8 ? List.of($$4, $$5.e()) : List.of($$4);
        }
        if ($$6 > $$7) {
            return List.of($$4);
        }
        if ($$2.i() < $$8) {
            return List.of($$4);
        }
        return $$2.h() ? List.of($$5) : List.of($$4);
    }

    @Override
    protected boolean a(ddc $$02, jd $$1) {
        return super.a($$02, $$1) || $$02.a($$1, (dtc $$0) -> $$0.a(this.h.a()));
    }

    @Override
    protected void a(ddc $$02, BiConsumer<jd, dtc> $$1, ayw $$2, jd $$3, efe $$4) {
        if ($$02.a($$3, (dtc $$0) -> $$0.a(this.h.b()))) {
            dtc $$5 = this.h.c().a($$2, $$3);
            $$1.accept($$3, this.a($$02, $$3, $$5));
        } else {
            super.a($$02, $$1, $$2, $$3, $$4);
        }
    }

    @Override
    protected egh<?> a() {
        return egh.a;
    }
}

