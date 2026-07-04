/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.UUID;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public interface dxp<T extends dxg> {
    @Nullable
    public T a(int var1);

    @Nullable
    public T a(UUID var1);

    public Iterable<T> a();

    public <U extends T> void a(dxn<T, U> var1, axa<U> var2);

    public void a(ewx var1, Consumer<T> var2);

    public <U extends T> void a(dxn<T, U> var1, ewx var2, axa<U> var3);
}

