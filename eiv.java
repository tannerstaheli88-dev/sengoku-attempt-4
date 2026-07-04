/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.apache.commons.lang3.mutable.MutableBoolean;

public final class eiv
extends Record {
    private final jm<ebq<?, ?>> e;
    private final List<eiy> f;
    public static final Codec<eiv> a = RecordCodecBuilder.create($$02 -> $$02.group((App)ebq.b.fieldOf("feature").forGetter($$0 -> $$0.e), (App)eiy.b.listOf().fieldOf("placement").forGetter($$0 -> $$0.f)).apply((Applicative)$$02, eiv::new));
    public static final Codec<jm<eiv>> b = akn.a(lu.aQ, a);
    public static final Codec<jq<eiv>> c = kb.a(lu.aQ, a);
    public static final Codec<List<jq<eiv>>> d = kb.a(lu.aQ, a, true).listOf();

    public eiv(jm<ebq<?, ?>> $$0, List<eiy> $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    public boolean a(dds $$0, duz $$1, ayw $$2, jd $$3) {
        return this.a(new eiw($$0, $$1, Optional.empty()), $$2, $$3);
    }

    public boolean b(dds $$0, duz $$1, ayw $$2, jd $$3) {
        return this.a(new eiw($$0, $$1, Optional.of(this)), $$2, $$3);
    }

    private boolean a(eiw $$0, ayw $$1, jd $$2) {
        Stream<jd> $$32 = Stream.of($$2);
        for (eiy $$42 : this.f) {
            $$32 = $$32.flatMap($$3 -> $$42.a_($$0, $$1, (jd)$$3));
        }
        ebq<?, ?> $$5 = this.e.a();
        MutableBoolean $$6 = new MutableBoolean();
        $$32.forEach($$4 -> {
            if ($$5.a($$0.d(), $$0.f(), $$1, (jd)$$4)) {
                $$6.setTrue();
            }
        });
        return $$6.isTrue();
    }

    public Stream<ebq<?, ?>> a() {
        return this.e.a().a();
    }

    @Override
    public String toString() {
        return "Placed " + String.valueOf(this.e);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{eiv.class, "feature;placement", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{eiv.class, "feature;placement", "e", "f"}, this, $$0);
    }

    public jm<ebq<?, ?>> b() {
        return this.e;
    }

    public List<eiy> c() {
        return this.f;
    }
}

