/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.ints.IntIterator
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntIterator;
import java.util.List;
import java.util.stream.IntStream;

public class emy
extends enq {
    public static final MapCodec<emy> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)ens.a.fieldOf("delegate").forGetter($$0 -> $$0.b), (App)bpw.e.fieldOf("limit").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, emy::new));
    private final enq b;
    private final bpw c;

    public emy(enq $$0, bpw $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    @Override
    protected ens<?> a() {
        return ens.o;
    }

    @Override
    public final List<ent.c> a(ddl $$0, jd $$1, jd $$2, List<ent.c> $$3, List<ent.c> $$4, enp $$5) {
        if (this.c.b() == 0 || $$4.isEmpty()) {
            return $$4;
        }
        if ($$3.size() != $$4.size()) {
            ad.b("Original block info list not in sync with processed list, skipping processing. Original size: " + $$3.size() + ", Processed size: " + $$4.size());
            return $$4;
        }
        ayw $$6 = ayw.a($$0.E().C()).e().a($$1);
        int $$7 = Math.min(this.c.a($$6), $$4.size());
        if ($$7 < 1) {
            return $$4;
        }
        IntArrayList $$8 = ad.a(IntStream.range(0, $$4.size()), $$6);
        IntIterator $$9 = $$8.intIterator();
        int $$10 = 0;
        while ($$9.hasNext() && $$10 < $$7) {
            ent.c $$13;
            int $$11 = $$9.nextInt();
            ent.c $$12 = $$3.get($$11);
            ent.c $$14 = this.b.a((dcz)$$0, $$1, $$2, $$12, $$13 = $$4.get($$11), $$5);
            if ($$14 == null || $$13.equals($$14)) continue;
            ++$$10;
            $$4.set($$11, $$14);
        }
        return $$4;
    }
}

