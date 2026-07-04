/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.function.Predicate;

public interface dvo<T> {
    public int a(T var1);

    public boolean a(Predicate<T> var1);

    public T a(int var1);

    public void a(vw var1);

    public void b(vw var1);

    public int a();

    public int b();

    public dvo<T> c();

    public static interface a {
        public <A> dvo<A> create(int var1, jr<A> var2, dvp<A> var3, List<A> var4);
    }
}

