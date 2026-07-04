/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public interface aty {
    public CompletableFuture<Void> a(a var1, aue var2, bnf var3, bnf var4, Executor var5, Executor var6);

    default public String c() {
        return this.getClass().getSimpleName();
    }

    public static interface a {
        public <T> CompletableFuture<T> a(T var1);
    }
}

