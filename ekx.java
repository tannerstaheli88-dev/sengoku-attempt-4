/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ekx
extends ekz {
    public static final MapCodec<ekx> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)ekz.f.listOf().fieldOf("elements").forGetter($$0 -> $$0.b), ekx.e()).apply((Applicative)$$02, ekx::new));
    private final List<ekz> b;

    public ekx(List<ekz> $$0, elb.a $$1) {
        super($$1);
        if ($$0.isEmpty()) {
            throw new IllegalArgumentException("Elements are empty");
        }
        this.b = $$0;
        this.b($$1);
    }

    @Override
    public kh a(enu $$0, dmm $$1) {
        int $$2 = 0;
        int $$3 = 0;
        int $$4 = 0;
        for (ekz $$5 : this.b) {
            kh $$6 = $$5.a($$0, $$1);
            $$2 = Math.max($$2, $$6.u());
            $$3 = Math.max($$3, $$6.v());
            $$4 = Math.max($$4, $$6.w());
        }
        return new kh($$2, $$3, $$4);
    }

    @Override
    public List<ent.c> a(enu $$0, jd $$1, dmm $$2, ayw $$3) {
        return this.b.get(0).a($$0, $$1, $$2, $$3);
    }

    @Override
    public ejj a(enu $$02, jd $$1, dmm $$2) {
        Stream<ejj> $$32 = this.b.stream().filter($$0 -> $$0 != eks.b).map($$3 -> $$3.a($$02, $$1, $$2));
        return ejj.b($$32::iterator).orElseThrow(() -> new IllegalStateException("Unable to calculate boundingbox for ListPoolElement"));
    }

    @Override
    public boolean a(enu $$0, dds $$1, ddq $$2, duz $$3, jd $$4, jd $$5, dmm $$6, ejj $$7, ayw $$8, end $$9, boolean $$10) {
        for (ekz $$11 : this.b) {
            if ($$11.a($$0, $$1, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9, $$10)) continue;
            return false;
        }
        return true;
    }

    @Override
    public ela<?> a() {
        return ela.b;
    }

    @Override
    public ekz a(elb.a $$0) {
        super.a($$0);
        this.b($$0);
        return this;
    }

    public String toString() {
        return "List[" + this.b.stream().map(Object::toString).collect(Collectors.joining(", ")) + "]";
    }

    private void b(elb.a $$0) {
        this.b.forEach($$1 -> $$1.a($$0));
    }
}

