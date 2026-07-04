/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Optional;

public class bpe {
    private bpe() {
    }

    public static int a(List<? extends bpd> $$0) {
        long $$1 = 0L;
        for (bpd bpd2 : $$0) {
            $$1 += (long)bpd2.a().a();
        }
        if ($$1 > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Sum of weights must be <= 2147483647");
        }
        return (int)$$1;
    }

    public static <T extends bpd> Optional<T> a(ayw $$0, List<T> $$1, int $$2) {
        if ($$2 < 0) {
            throw ad.b(new IllegalArgumentException("Negative total weight in getRandomItem"));
        }
        if ($$2 == 0) {
            return Optional.empty();
        }
        int $$3 = $$0.a($$2);
        return bpe.a($$1, $$3);
    }

    public static <T extends bpd> Optional<T> a(List<T> $$0, int $$1) {
        for (bpd $$2 : $$0) {
            if (($$1 -= $$2.a().a()) >= 0) continue;
            return Optional.of($$2);
        }
        return Optional.empty();
    }

    public static <T extends bpd> Optional<T> a(ayw $$0, List<T> $$1) {
        return bpe.a($$0, $$1, bpe.a($$1));
    }
}

