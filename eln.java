/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 */
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Comparator;

public class eln
extends ejq {
    public static final MapCodec<eln> d = eln.a(eln::new);

    public eln(ejr.c $$0) {
        super(elm::new, 21, 21, $$0);
    }

    @Override
    public void a(dds $$0, ddq $$1, duz $$2, ayw $$3, ejj $$4, dcd $$5, ekg $$6) {
        Comparator $$7 = azg.a(kh::i);
        for (ejv $$8 : $$6.c()) {
            if (!($$8 instanceof elm)) continue;
            elm $$9 = (elm)$$8;
            $$7.addAll($$9.b());
            eln.a($$4, $$0, $$9.c());
        }
        ObjectArrayList $$10 = new ObjectArrayList($$7.stream().toList());
        ayw $$11 = ayw.a($$0.C()).e().a($$6.b().g());
        ad.c($$10, $$11);
        int $$12 = Math.min($$7.size(), $$11.b(5, 8));
        for (jd $$13 : $$10) {
            if ($$12 > 0) {
                --$$12;
                eln.a($$4, $$0, $$13);
                continue;
            }
            if (!$$4.b($$13)) continue;
            $$0.a($$13, dga.I.o(), 2);
        }
    }

    private static void a(ejj $$0, dds $$12, jd $$2) {
        if ($$0.b($$2)) {
            $$12.a($$2, dga.J.o(), 2);
            $$12.a($$2, dqj.N).ifPresent($$1 -> $$1.a(ern.be, $$2.a()));
        }
    }

    @Override
    public eka<?> e() {
        return eka.b;
    }
}

