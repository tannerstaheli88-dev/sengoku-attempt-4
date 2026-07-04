/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;

public class gik
implements gim.a {
    final fgo a;
    private double b = Double.MIN_VALUE;
    private final int c = 12;
    @Nullable
    private a d;

    public gik(fgo $$0) {
        this.a = $$0;
    }

    @Override
    public void a(fbi $$0, gez $$1, double $$2, double $$3, double $$4) {
        double $$5 = ad.d();
        if ($$5 - this.b > 3.0E9) {
            this.b = $$5;
            guo $$6 = this.a.V();
            this.d = $$6 != null ? new a(this, $$6, $$2, $$4) : null;
        }
        if (this.d != null) {
            Map $$7 = this.d.b.getNow(null);
            double $$8 = this.a.j.l().b().d * 0.85;
            for (Map.Entry<dcd, String> $$9 : this.d.a.entrySet()) {
                dcd $$10 = $$9.getKey();
                Object $$11 = $$9.getValue();
                if ($$7 != null) {
                    $$11 = (String)$$11 + (String)$$7.get($$10);
                }
                String[] $$12 = ((String)$$11).split("\n");
                int $$13 = 0;
                for (String $$14 : $$12) {
                    gim.a($$0, $$1, $$14, kf.a($$10.e, 8), $$8 + (double)$$13, kf.a($$10.f, 8), -1, 0.15f, true, 0.0f, true);
                    $$13 -= 2;
                }
            }
        }
    }

    final class a {
        final Map<dcd, String> a;
        final CompletableFuture<Map<dcd, String>> b;

        a(gik gik2, guo $$0, double $$1, double $$2) {
            fzf $$3 = gik2.a.r;
            akq<dcw> $$4 = $$3.af();
            int $$5 = kf.a($$1);
            int $$6 = kf.a($$2);
            ImmutableMap.Builder $$7 = ImmutableMap.builder();
            fzb $$8 = $$3.i();
            for (int $$9 = $$5 - 12; $$9 <= $$5 + 12; ++$$9) {
                for (int $$10 = $$6 - 12; $$10 <= $$6 + 12; ++$$10) {
                    dcd $$11 = new dcd($$9, $$10);
                    Object $$12 = "";
                    dvi $$13 = $$8.a($$9, $$10, false);
                    $$12 = (String)$$12 + "Client: ";
                    if ($$13 == null) {
                        $$12 = (String)$$12 + "0n/a\n";
                    } else {
                        $$12 = (String)$$12 + ($$13.C() ? " E" : "");
                        $$12 = (String)$$12 + "\n";
                    }
                    $$7.put((Object)$$11, $$12);
                }
            }
            this.a = $$7.build();
            this.b = $$0.a(() -> {
                aqu $$4 = $$0.a($$4);
                if ($$4 == null) {
                    return ImmutableMap.of();
                }
                ImmutableMap.Builder $$5 = ImmutableMap.builder();
                aqs $$6 = $$4.l();
                for (int $$7 = $$5 - 12; $$7 <= $$5 + 12; ++$$7) {
                    for (int $$8 = $$6 - 12; $$8 <= $$6 + 12; ++$$8) {
                        dcd $$9 = new dcd($$7, $$8);
                        $$5.put((Object)$$9, (Object)("Server: " + $$6.a($$9)));
                    }
                }
                return $$5.build();
            });
        }
    }
}

