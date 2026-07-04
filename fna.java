/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.booleans.BooleanConsumer
 */
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.net.URI;

public class fna
extends fnb {
    private static final wz r = wz.c("chat.copy");
    private static final wz s = wz.c("chat.link.warning");
    private final String u;
    private final boolean v;

    public fna(BooleanConsumer $$0, String $$1, boolean $$2) {
        this($$0, (wz)fna.c($$2), (wz)wz.b($$1), $$1, $$2 ? wy.e : wy.g, $$2);
    }

    public fna(BooleanConsumer $$0, wz $$1, String $$2, boolean $$3) {
        this($$0, $$1, (wz)fna.a($$3, $$2), $$2, $$3 ? wy.e : wy.g, $$3);
    }

    public fna(BooleanConsumer $$0, wz $$1, URI $$2, boolean $$3) {
        this($$0, $$1, $$2.toString(), $$3);
    }

    public fna(BooleanConsumer $$0, wz $$1, wz $$2, URI $$3, wz $$4, boolean $$5) {
        this($$0, $$1, $$2, $$3.toString(), $$4, true);
    }

    public fna(BooleanConsumer $$0, wz $$1, wz $$2, String $$3, wz $$4, boolean $$5) {
        super($$0, $$1, $$2);
        this.a = $$5 ? wz.c("chat.link.open") : wy.f;
        this.b = $$4;
        this.v = !$$5;
        this.u = $$3;
    }

    protected static xn a(boolean $$0, String $$1) {
        return fna.c($$0).b(wy.v).b(wz.b($$1));
    }

    protected static xn c(boolean $$0) {
        return wz.c($$0 ? "chat.link.confirmTrusted" : "chat.link.confirm");
    }

    @Override
    protected void a(int $$02) {
        this.c(fim.a(this.a, (fim $$0) -> this.c.accept(true)).a(this.m / 2 - 50 - 105, $$02, 100, 20).a());
        this.c(fim.a(r, (fim $$0) -> {
            this.l();
            this.c.accept(false);
        }).a(this.m / 2 - 50, $$02, 100, 20).a());
        this.c(fim.a(this.b, (fim $$0) -> this.c.accept(false)).a(this.m / 2 - 50 + 105, $$02, 100, 20).a());
    }

    public void l() {
        this.l.o.a(this.u);
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        if (this.v) {
            $$0.a(this.o, s, this.m / 2, 110, 0xFFCCCC);
        }
    }

    public static void a(fod $$0, String $$1, boolean $$2) {
        fgo $$32 = fgo.Q();
        $$32.a(new fna($$3 -> {
            if ($$3) {
                ad.k().a($$1);
            }
            $$32.a($$0);
        }, $$1, $$2));
    }

    public static void a(fod $$0, URI $$1, boolean $$2) {
        fgo $$32 = fgo.Q();
        $$32.a(new fna($$3 -> {
            if ($$3) {
                ad.k().a($$1);
            }
            $$32.a($$0);
        }, $$1.toString(), $$2));
    }

    public static void a(fod $$0, URI $$1) {
        fna.a($$0, $$1, true);
    }

    public static void a(fod $$0, String $$1) {
        fna.a($$0, $$1, true);
    }

    public static fim.c b(fod $$0, String $$1, boolean $$2) {
        return $$3 -> fna.a($$0, $$1, $$2);
    }

    public static fim.c b(fod $$0, URI $$1, boolean $$2) {
        return $$3 -> fna.a($$0, $$1, $$2);
    }

    public static fim.c b(fod $$0, String $$1) {
        return fna.b($$0, $$1, true);
    }

    public static fim.c b(fod $$0, URI $$1) {
        return fna.b($$0, $$1, true);
    }
}

