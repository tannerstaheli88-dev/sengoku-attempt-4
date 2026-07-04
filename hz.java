/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class hz<T extends ev<T>>
implements hw<T> {
    private final ii<T> a;
    private final eq b;
    private final boolean c;

    public hz(ii<T> $$0, eq $$1, boolean $$2) {
        this.a = $$0;
        this.b = $$1;
        this.c = $$2;
    }

    public void a(T $$0, hs<T> $$12, hu $$22) {
        $$12.e();
        List<hw<T>> $$3 = this.a.b();
        hv $$4 = $$12.b();
        if ($$4 != null) {
            $$4.a($$22.c(), this.a.a(), this.a.b().size());
        }
        int $$5 = $$22.c() + 1;
        hu.a $$6 = this.c ? $$22.e() : $$12.b($$5);
        hu $$7 = new hu($$5, this.b, $$6);
        ia.a($$12, $$7, $$3, ($$1, $$2) -> new ho<ev>($$1, $$2.bind($$0)));
    }

    @Override
    public /* synthetic */ void execute(Object object, hs hs2, hu hu2) {
        this.a((ev)object, hs2, hu2);
    }
}

