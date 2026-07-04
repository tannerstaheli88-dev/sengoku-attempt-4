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
import java.util.Optional;

public class as {
    public static final Codec<as> a = RecordCodecBuilder.create($$0 -> $$0.group((App)cuq.d.fieldOf("icon").forGetter(as::c), (App)xb.a.fieldOf("title").forGetter(as::a), (App)xb.a.fieldOf("description").forGetter(as::b), (App)akr.a.optionalFieldOf("background").forGetter(as::d), (App)am.d.optionalFieldOf("frame", (Object)am.a).forGetter(as::e), (App)Codec.BOOL.optionalFieldOf("show_toast", (Object)true).forGetter(as::h), (App)Codec.BOOL.optionalFieldOf("announce_to_chat", (Object)true).forGetter(as::i), (App)Codec.BOOL.optionalFieldOf("hidden", (Object)false).forGetter(as::j)).apply((Applicative)$$0, as::new));
    public static final yx<wk, as> b = yx.a(as::a, as::b);
    private final wz c;
    private final wz d;
    private final cuq e;
    private final Optional<akr> f;
    private final am g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private float k;
    private float l;

    public as(cuq $$0, wz $$1, wz $$2, Optional<akr> $$3, am $$4, boolean $$5, boolean $$6, boolean $$7) {
        this.c = $$1;
        this.d = $$2;
        this.e = $$0;
        this.f = $$3;
        this.g = $$4;
        this.h = $$5;
        this.i = $$6;
        this.j = $$7;
    }

    public void a(float $$0, float $$1) {
        this.k = $$0;
        this.l = $$1;
    }

    public wz a() {
        return this.c;
    }

    public wz b() {
        return this.d;
    }

    public cuq c() {
        return this.e;
    }

    public Optional<akr> d() {
        return this.f;
    }

    public am e() {
        return this.g;
    }

    public float f() {
        return this.k;
    }

    public float g() {
        return this.l;
    }

    public boolean h() {
        return this.h;
    }

    public boolean i() {
        return this.i;
    }

    public boolean j() {
        return this.j;
    }

    private void a(wk $$0) {
        xb.d.encode($$0, this.c);
        xb.d.encode($$0, this.d);
        cuq.i.encode($$0, this.e);
        $$0.a(this.g);
        int $$1 = 0;
        if (this.f.isPresent()) {
            $$1 |= 1;
        }
        if (this.h) {
            $$1 |= 2;
        }
        if (this.j) {
            $$1 |= 4;
        }
        $$0.p($$1);
        this.f.ifPresent($$0::a);
        $$0.a(this.k);
        $$0.a(this.l);
    }

    private static as b(wk $$0) {
        wz $$1 = (wz)xb.d.decode($$0);
        wz $$2 = (wz)xb.d.decode($$0);
        cuq $$3 = (cuq)cuq.i.decode($$0);
        am $$4 = $$0.b(am.class);
        int $$5 = $$0.readInt();
        Optional<akr> $$6 = ($$5 & 1) != 0 ? Optional.of($$0.q()) : Optional.empty();
        boolean $$7 = ($$5 & 2) != 0;
        boolean $$8 = ($$5 & 4) != 0;
        as $$9 = new as($$3, $$1, $$2, $$6, $$4, $$7, false, $$8);
        $$9.a($$0.readFloat(), $$0.readFloat());
        return $$9;
    }
}

