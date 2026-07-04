/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Sets;
import java.util.Set;

public class giz
implements gim.a {
    private static final int a = 60;
    private final Set<kf> b = Sets.newHashSet();

    giz() {
    }

    @Override
    public void a() {
        this.b.clear();
    }

    public void a(kf $$0) {
        this.b.add($$0);
    }

    public void b(kf $$0) {
        this.b.remove($$0);
    }

    @Override
    public void a(fbi $$0, gez $$1, double $$2, double $$32, double $$4) {
        jd $$5 = jd.a($$2, $$32, $$4);
        this.b.forEach($$3 -> {
            if ($$5.a($$3.k(), 60.0)) {
                giz.a($$0, $$1, $$3);
            }
        });
    }

    private static void a(fbi $$0, gez $$1, kf $$2) {
        gim.a($$0, $$1, $$2.k(), 0.2f, 1.0f, 0.2f, 0.15f);
    }
}

