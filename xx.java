/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 *  it.unimi.dsi.fastutil.ints.Int2IntFunction
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

public class xx {
    private final String a;
    private final List<xw> b;
    private final Int2IntFunction c;

    private xx(String $$0, List<xw> $$1, Int2IntFunction $$2) {
        this.a = $$0;
        this.b = ImmutableList.copyOf($$1);
        this.c = $$2;
    }

    public String a() {
        return this.a;
    }

    public List<aya> a(int $$0, int $$1, boolean $$2) {
        if ($$1 == 0) {
            return ImmutableList.of();
        }
        ArrayList $$3 = Lists.newArrayList();
        xw $$4 = this.b.get($$0);
        int $$5 = $$0;
        for (int $$6 = 1; $$6 < $$1; ++$$6) {
            int $$7 = $$0 + $$6;
            xw $$8 = this.b.get($$7);
            if ($$8.equals($$4)) continue;
            String $$9 = this.a.substring($$5, $$7);
            $$3.add($$2 ? aya.backward($$9, $$4, this.c) : aya.forward($$9, $$4));
            $$4 = $$8;
            $$5 = $$7;
        }
        if ($$5 < $$0 + $$1) {
            String $$10 = this.a.substring($$5, $$0 + $$1);
            $$3.add($$2 ? aya.backward($$10, $$4, this.c) : aya.forward($$10, $$4));
        }
        return $$2 ? Lists.reverse((List)$$3) : $$3;
    }

    public static xx a(xe $$02) {
        return xx.a($$02, $$0 -> $$0, $$0 -> $$0);
    }

    public static xx a(xe $$0, Int2IntFunction $$1, UnaryOperator<String> $$2) {
        StringBuilder $$3 = new StringBuilder();
        ArrayList $$4 = Lists.newArrayList();
        $$0.a(($$22, $$32) -> {
            azj.c($$32, $$22, ($$2, $$3, $$4) -> {
                $$3.appendCodePoint($$4);
                int $$5 = Character.charCount($$4);
                for (int $$6 = 0; $$6 < $$5; ++$$6) {
                    $$4.add($$3);
                }
                return true;
            });
            return Optional.empty();
        }, xw.a);
        return new xx((String)$$2.apply($$3.toString()), $$4, $$1);
    }
}

