/*
 * Decompiled with CFR 0.152.
 */
public interface ajx<T> {
    public yx<? super wk, T> codec();

    default public ajw<T> a(int $$0) {
        return new ajw($$0, this);
    }

    public T copy(T var1);

    public static <T> ajx<T> a(yx<? super wk, T> $$0) {
        return () -> $$0;
    }

    public static interface a<T>
    extends ajx<T> {
        @Override
        default public T copy(T $$0) {
            return $$0;
        }
    }
}

