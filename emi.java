/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;

public class emi
extends ejr {
    public static final MapCodec<emi> d = RecordCodecBuilder.mapCodec($$02 -> $$02.group(emi.a($$02), (App)Codec.BOOL.fieldOf("is_beached").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, emi::new));
    public final boolean e;

    public emi(ejr.c $$0, boolean $$1) {
        super($$0);
        this.e = $$1;
    }

    @Override
    public Optional<ejr.b> a(ejr.a $$0) {
        dyy.a $$12 = this.e ? dyy.a.a : dyy.a.c;
        return emi.a($$0, $$12, $$1 -> this.a((ekj)$$1, $$0));
    }

    private void a(ekj $$0, ejr.a $$1) {
        dmm $$2 = dmm.a($$1.f());
        jd $$3 = new jd($$1.h().d(), 90, $$1.h().e());
        emh.a $$4 = emh.a($$1.e(), $$3, $$2, $$0, $$1.f(), this.e);
        if ($$4.l()) {
            int $$8;
            ejj $$5 = $$4.f();
            if (this.e) {
                int $$6 = ejr.b($$1, $$5.h(), $$5.d(), $$5.j(), $$5.f());
                int $$7 = $$4.a($$6, $$1.f());
            } else {
                $$8 = ejr.a($$1, $$5.h(), $$5.d(), $$5.j(), $$5.f());
            }
            $$4.c($$8);
        }
    }

    @Override
    public eka<?> e() {
        return eka.m;
    }
}

