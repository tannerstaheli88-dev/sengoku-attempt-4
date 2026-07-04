/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class fir {
    private static final aya a = aya.codepoint(32, xw.a);

    private static String a(String $$0) {
        return fgo.Q().m.K().c() != false ? $$0 : n.a($$0);
    }

    public static List<aya> a(xe $$0, int $$12, fhx $$22) {
        fgd $$3 = new fgd();
        $$0.a(($$1, $$2) -> {
            $$3.a(xe.a(fir.a($$2), $$1));
            return Optional.empty();
        }, xw.a);
        ArrayList $$4 = Lists.newArrayList();
        $$22.b().a($$3.b(), $$12, xw.a, ($$1, $$2) -> {
            aya $$3 = tw.a().a((xe)$$1);
            $$4.add($$2 != false ? aya.composite(a, $$3) : $$3);
        });
        if ($$4.isEmpty()) {
            return Lists.newArrayList((Object[])new aya[]{aya.a});
        }
        return $$4;
    }
}

