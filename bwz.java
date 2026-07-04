/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.Applicative;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class bwz {
    private static final int a = 10;
    private static final int b = 7;
    private static final int[][] c = new int[][]{{1, 1}, {3, 3}, {5, 5}, {6, 5}, {7, 7}, {10, 7}};

    public static bws<btw> a(float $$0) {
        return bwz.a($$0, true);
    }

    public static bws<btw> a(float $$02, boolean $$1) {
        return bwz.a($$02, $$0 -> cem.a($$0, 10, 7), $$1 ? $$0 -> true : $$0 -> !$$0.bi());
    }

    public static bvi<btw> a(float $$02, int $$1, int $$22) {
        return bwz.a($$02, $$2 -> cem.a($$2, $$1, $$22), (btw $$0) -> true);
    }

    public static bvi<btw> b(float $$02) {
        return bwz.a($$02, $$0 -> bwz.a($$0, 10, 7), (btw $$0) -> true);
    }

    public static bvi<btw> c(float $$0) {
        return bwz.a($$0, bwz::a, bsr::bi);
    }

    private static bws<btw> a(float $$0, Function<btw, exc> $$1, Predicate<btw> $$2) {
        return byu.a((byu.b<E> $$32) -> $$32.group($$32.c(ccs.m)).apply((Applicative)$$32, $$3 -> ($$4, $$5, $$6) -> {
            if (!$$2.test((btw)$$5)) {
                return false;
            }
            Optional<exc> $$7 = Optional.ofNullable((exc)$$1.apply((btw)$$5));
            $$3.a($$7.map($$1 -> new ccv((exc)$$1, $$0, 0)));
            return true;
        }));
    }

    @Nullable
    private static exc a(btw $$0) {
        exc $$1 = null;
        exc $$2 = null;
        for (int[] $$3 : c) {
            $$2 = $$1 == null ? bvj.a($$0, $$3[0], $$3[1]) : $$0.dm().e($$0.dm().a($$1).d().d($$3[0], $$3[1], $$3[0]));
            if ($$2 == null || $$0.dO().b_(jd.a($$2)).c()) {
                return $$1;
            }
            $$1 = $$2;
        }
        return $$2;
    }

    @Nullable
    private static exc a(btw $$0, int $$1, int $$2) {
        exc $$3 = $$0.g(0.0f);
        return ceh.a($$0, $$1, $$2, -2, $$3.c, $$3.e, 1.5707963705062866);
    }
}

