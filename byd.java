/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 */
import com.mojang.datafixers.util.Pair;
import java.util.Iterator;
import java.util.List;

public class byd {
    public static <E extends btn> bws<E> a(List<Pair<? extends byx<? super E>, Integer>> $$0) {
        return byd.a($$0, bvv.a.b, bvv.b.a);
    }

    public static <E extends btn> bws<E> a(List<Pair<? extends byx<? super E>, Integer>> $$0, bvv.a $$12, bvv.b $$2) {
        bxq $$3 = new bxq();
        $$0.forEach($$1 -> $$3.a((byx)$$1.getFirst(), (Integer)$$1.getSecond()));
        return byu.a((byu.b<E> $$32) -> $$32.a(($$3, $$4, $$5) -> {
            byx $$6;
            if ($$12 == bvv.a.b) {
                $$3.a();
            }
            Iterator iterator = $$3.iterator();
            while (iterator.hasNext() && (!($$6 = (byx)iterator.next()).trigger($$3, $$4, $$5) || $$2 != bvv.b.a)) {
            }
            return true;
        }));
    }
}

