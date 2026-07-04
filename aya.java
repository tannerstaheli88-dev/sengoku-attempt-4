/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  it.unimi.dsi.fastutil.ints.Int2IntFunction
 */
import com.google.common.collect.ImmutableList;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.List;

@FunctionalInterface
public interface aya {
    public static final aya a = $$0 -> true;

    public boolean accept(ayb var1);

    public static aya codepoint(int $$0, xw $$1) {
        return $$2 -> $$2.accept(0, $$1, $$0);
    }

    public static aya forward(String $$0, xw $$1) {
        if ($$0.isEmpty()) {
            return a;
        }
        return $$2 -> azj.a($$0, $$1, $$2);
    }

    public static aya forward(String $$0, xw $$1, Int2IntFunction $$2) {
        if ($$0.isEmpty()) {
            return a;
        }
        return $$3 -> azj.a($$0, $$1, aya.decorateOutput($$3, $$2));
    }

    public static aya backward(String $$0, xw $$1) {
        if ($$0.isEmpty()) {
            return a;
        }
        return $$2 -> azj.b($$0, $$1, $$2);
    }

    public static aya backward(String $$0, xw $$1, Int2IntFunction $$2) {
        if ($$0.isEmpty()) {
            return a;
        }
        return $$3 -> azj.b($$0, $$1, aya.decorateOutput($$3, $$2));
    }

    public static ayb decorateOutput(ayb $$0, Int2IntFunction $$1) {
        return ($$2, $$3, $$4) -> $$0.accept($$2, $$3, (Integer)$$1.apply((Object)$$4));
    }

    public static aya composite() {
        return a;
    }

    public static aya composite(aya $$0) {
        return $$0;
    }

    public static aya composite(aya $$0, aya $$1) {
        return aya.fromPair($$0, $$1);
    }

    public static aya composite(aya ... $$0) {
        return aya.fromList((List<aya>)ImmutableList.copyOf((Object[])$$0));
    }

    public static aya composite(List<aya> $$0) {
        int $$1 = $$0.size();
        switch ($$1) {
            case 0: {
                return a;
            }
            case 1: {
                return $$0.get(0);
            }
            case 2: {
                return aya.fromPair($$0.get(0), $$0.get(1));
            }
        }
        return aya.fromList((List<aya>)ImmutableList.copyOf($$0));
    }

    public static aya fromPair(aya $$0, aya $$1) {
        return $$2 -> $$0.accept($$2) && $$1.accept($$2);
    }

    public static aya fromList(List<aya> $$0) {
        return $$1 -> {
            for (aya $$2 : $$0) {
                if ($$2.accept($$1)) continue;
                return false;
            }
            return true;
        };
    }
}

