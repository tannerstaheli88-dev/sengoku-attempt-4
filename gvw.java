/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public class gvw {
    private boolean a;
    @Nullable
    private gvq.b b;
    @Nullable
    private String c;
    @Nullable
    private final String d;

    public gvw(@Nullable String $$0) {
        this.d = $$0;
    }

    public void a(gvr.a $$0) {
        if (this.c != null) {
            $$0.a(gvq.j, !this.c.equals("vanilla"));
        }
        $$0.a(gvq.k, this.a());
    }

    private gvq.c a() {
        fzt $$0 = fgo.Q().S();
        if ($$0 != null && $$0.e()) {
            return gvq.c.a;
        }
        if (fgo.Q().U()) {
            return gvq.c.b;
        }
        return gvq.c.c;
    }

    public boolean a(gvn $$02) {
        if (this.a || this.b == null || this.c == null) {
            return false;
        }
        this.a = true;
        $$02.send(gvo.b, $$0 -> {
            $$0.a(gvq.n, this.b);
            if (this.d != null) {
                $$0.a(gvq.o, this.d);
            }
        });
        return true;
    }

    public void a(dct $$0, boolean $$1) {
        this.b = switch ($$0) {
            default -> throw new MatchException(null, null);
            case dct.a -> {
                if ($$1) {
                    yield gvq.b.e;
                }
                yield gvq.b.a;
            }
            case dct.b -> gvq.b.b;
            case dct.c -> gvq.b.c;
            case dct.d -> gvq.b.d;
        };
    }

    public void a(String $$0) {
        this.c = $$0;
    }
}

