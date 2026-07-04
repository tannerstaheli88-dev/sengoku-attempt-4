/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

public class cwx
implements cxy {
    public static final Codec<cwx> a = RecordCodecBuilder.create($$02 -> $$02.group((App)cwy.c.fieldOf("material").forGetter(cwx::b), (App)cxa.c.fieldOf("pattern").forGetter(cwx::a), (App)Codec.BOOL.optionalFieldOf("show_in_tooltip", (Object)true).forGetter($$0 -> $$0.f)).apply((Applicative)$$02, cwx::new));
    public static final yx<wk, cwx> b = yx.a(cwy.d, cwx::b, cxa.d, cwx::a, yv.b, $$0 -> $$0.f, cwx::new);
    private static final wz c = wz.c(ad.a("item", akr.b("smithing_template.upgrade"))).a(n.h);
    private final jm<cwy> d;
    private final jm<cxa> e;
    private final boolean f;
    private final Function<jm<csg>, akr> g;
    private final Function<jm<csg>, akr> h;

    private cwx(jm<cwy> $$0, jm<cxa> $$1, boolean $$2, Function<jm<csg>, akr> $$3, Function<jm<csg>, akr> $$4) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
    }

    public cwx(jm<cwy> $$0, jm<cxa> $$1, boolean $$22) {
        this.d = $$0;
        this.e = $$1;
        this.g = ad.b((T $$2) -> {
            akr $$3 = ((cxa)$$1.a()).a();
            String $$4 = cwx.b($$0, $$2);
            return $$3.a($$1 -> "trims/models/armor/" + $$1 + "_leggings_" + $$4);
        });
        this.h = ad.b((T $$2) -> {
            akr $$3 = ((cxa)$$1.a()).a();
            String $$4 = cwx.b($$0, $$2);
            return $$3.a($$1 -> "trims/models/armor/" + $$1 + "_" + $$4);
        });
        this.f = $$22;
    }

    public cwx(jm<cwy> $$0, jm<cxa> $$1) {
        this($$0, $$1, true);
    }

    private static String b(jm<cwy> $$0, jm<csg> $$1) {
        Map<jm<csg>, String> $$2 = $$0.a().d();
        String $$3 = $$2.get($$1);
        if ($$3 != null) {
            return $$3;
        }
        return $$0.a().a();
    }

    public boolean a(jm<cxa> $$0, jm<cwy> $$1) {
        return $$0.equals(this.e) && $$1.equals(this.d);
    }

    public jm<cxa> a() {
        return this.e;
    }

    public jm<cwy> b() {
        return this.d;
    }

    public akr a(jm<csg> $$0) {
        return this.g.apply($$0);
    }

    public akr b(jm<csg> $$0) {
        return this.h.apply($$0);
    }

    public boolean equals(Object $$0) {
        if ($$0 instanceof cwx) {
            cwx $$1 = (cwx)$$0;
            return this.f == $$1.f && this.e.equals($$1.e) && this.d.equals($$1.d);
        }
        return false;
    }

    public int hashCode() {
        int $$0 = this.d.hashCode();
        $$0 = 31 * $$0 + this.e.hashCode();
        $$0 = 31 * $$0 + (this.f ? 1 : 0);
        return $$0;
    }

    @Override
    public void a(cul.b $$0, Consumer<wz> $$1, cwm $$2) {
        if (!this.f) {
            return;
        }
        $$1.accept(c);
        $$1.accept(wy.a().b(this.e.a().a(this.d)));
        $$1.accept(wy.a().b(this.d.a().e()));
    }

    public cwx a(boolean $$0) {
        return new cwx(this.d, this.e, $$0, this.g, this.h);
    }
}

