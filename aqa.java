/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.jetbrains.annotations.Contract
 */
import javax.annotation.Nullable;
import org.jetbrains.annotations.Contract;

public class aqa {
    private static final int c = 33;
    private static final int d = 32;
    private static final int e = 31;
    private static final dwc f = dvy.a.a(dvz.n);
    public static final int a = f.c().c();
    public static final int b = 33 + a;

    @Nullable
    public static dvz a(int $$0) {
        return aqa.a($$0 - 33, null);
    }

    @Nullable
    @Contract(value="_,!null->!null;_,_->_")
    public static dvz a(int $$0, @Nullable dvz $$1) {
        if ($$0 > a) {
            return $$1;
        }
        if ($$0 <= 0) {
            return dvz.n;
        }
        return f.c().a($$0);
    }

    public static dvz b(int $$0) {
        return aqa.a($$0, dvz.c);
    }

    public static int a(dvz $$0) {
        return 33 + f.a($$0);
    }

    public static aql c(int $$0) {
        if ($$0 <= 31) {
            return aql.d;
        }
        if ($$0 <= 32) {
            return aql.c;
        }
        if ($$0 <= 33) {
            return aql.b;
        }
        return aql.a;
    }

    public static int a(aql $$0) {
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case aql.a -> b;
            case aql.b -> 33;
            case aql.c -> 32;
            case aql.d -> 31;
        };
    }

    public static boolean d(int $$0) {
        return $$0 <= 31;
    }

    public static boolean e(int $$0) {
        return $$0 <= 32;
    }

    public static boolean f(int $$0) {
        return $$0 <= b;
    }
}

