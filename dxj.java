/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.util.concurrent.CompletableFuture;

public interface dxj<T>
extends AutoCloseable {
    public CompletableFuture<dxe<T>> a(dcd var1);

    public void a(dxe<T> var1);

    public void a(boolean var1);

    @Override
    default public void close() throws IOException {
    }
}

