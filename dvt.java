/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.Validate
 */
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import org.apache.commons.lang3.Validate;

public class dvt<T>
implements dvo<T> {
    private final jr<T> a;
    @Nullable
    private T b;
    private final dvp<T> c;

    public dvt(jr<T> $$0, dvp<T> $$1, List<T> $$2) {
        this.a = $$0;
        this.c = $$1;
        if ($$2.size() > 0) {
            Validate.isTrue(($$2.size() <= 1 ? 1 : 0) != 0, (String)"Can't initialize SingleValuePalette with %d values.", (long)$$2.size());
            this.b = $$2.get(0);
        }
    }

    public static <A> dvo<A> a(int $$0, jr<A> $$1, dvp<A> $$2, List<A> $$3) {
        return new dvt<A>($$1, $$2, $$3);
    }

    @Override
    public int a(T $$0) {
        if (this.b == null || this.b == $$0) {
            this.b = $$0;
            return 0;
        }
        return this.c.onResize(1, $$0);
    }

    @Override
    public boolean a(Predicate<T> $$0) {
        if (this.b == null) {
            throw new IllegalStateException("Use of an uninitialized palette");
        }
        return $$0.test(this.b);
    }

    @Override
    public T a(int $$0) {
        if (this.b == null || $$0 != 0) {
            throw new IllegalStateException("Missing Palette entry for id " + $$0 + ".");
        }
        return this.b;
    }

    @Override
    public void a(vw $$0) {
        this.b = this.a.b($$0.l());
    }

    @Override
    public void b(vw $$0) {
        if (this.b == null) {
            throw new IllegalStateException("Use of an uninitialized palette");
        }
        $$0.c(this.a.a(this.b));
    }

    @Override
    public int a() {
        if (this.b == null) {
            throw new IllegalStateException("Use of an uninitialized palette");
        }
        return wq.a(this.a.a(this.b));
    }

    @Override
    public int b() {
        return 1;
    }

    @Override
    public dvo<T> c() {
        if (this.b == null) {
            throw new IllegalStateException("Use of an uninitialized palette");
        }
        return this;
    }
}

