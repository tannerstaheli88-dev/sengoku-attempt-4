/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Multimap
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class dar
extends Record
implements dat {
    private final akr b;
    private final jm<bur> d;
    private final daj e;
    private final buu.a f;
    public static final MapCodec<dar> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)akr.a.fieldOf("id").forGetter(dar::b), (App)bur.a.fieldOf("attribute").forGetter(dar::c), (App)daj.b.fieldOf("amount").forGetter(dar::d), (App)buu.a.f.fieldOf("operation").forGetter(dar::e)).apply((Applicative)$$0, dar::new));

    public dar(akr $$0, jm<bur> $$1, daj $$2, buu.a $$3) {
        this.b = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
    }

    private akr a(azk $$0) {
        return this.b.g("/" + $$0.c());
    }

    public buu a(int $$0, azk $$1) {
        return new buu(this.a($$1), this.d().a($$0), this.e());
    }

    @Override
    public void a(aqu $$0, int $$1, dab $$2, bsr $$3, exc $$4, boolean $$5) {
        if ($$5 && $$3 instanceof btn) {
            btn $$6 = (btn)$$3;
            $$6.eS().a((Multimap<jm<bur>, buu>)this.a($$1, $$2.b()));
        }
    }

    @Override
    public void a(dab $$0, bsr $$1, exc $$2, int $$3) {
        if ($$1 instanceof btn) {
            btn $$4 = (btn)$$1;
            $$4.eS().b((Multimap<jm<bur>, buu>)this.a($$3, $$0.b()));
        }
    }

    private HashMultimap<jm<bur>, buu> a(int $$0, bsy $$1) {
        HashMultimap $$2 = HashMultimap.create();
        $$2.put(this.d, (Object)this.a($$0, (azk)$$1));
        return $$2;
    }

    public MapCodec<dar> a() {
        return a;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dar.class, "id;attribute;amount;operation", "b", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dar.class, "id;attribute;amount;operation", "b", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dar.class, "id;attribute;amount;operation", "b", "d", "e", "f"}, this, $$0);
    }

    public akr b() {
        return this.b;
    }

    public jm<bur> c() {
        return this.d;
    }

    public daj d() {
        return this.e;
    }

    public buu.a e() {
        return this.f;
    }
}

