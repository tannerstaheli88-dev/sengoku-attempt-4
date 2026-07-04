/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.ResultConsumer
 *  com.mojang.brigadier.exceptions.CommandExceptionType
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.ResultConsumer;
import com.mojang.brigadier.exceptions.CommandExceptionType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import javax.annotation.Nullable;

public interface ev<T extends ev<T>> {
    public boolean c(int var1);

    public T b(eq var1);

    public eq p();

    default public T a_() {
        return this.b(eq.a);
    }

    public CommandDispatcher<T> x();

    public void a(CommandExceptionType var1, Message var2, boolean var3, @Nullable hv var4);

    public boolean y();

    default public void a(CommandSyntaxException $$0, boolean $$1, @Nullable hv $$2) {
        this.a($$0.getType(), $$0.getRawMessage(), $$1, $$2);
    }

    public static <T extends ev<T>> ResultConsumer<T> b_() {
        return ($$0, $$1, $$2) -> ((ev)$$0.getSource()).p().onResult($$1, $$2);
    }
}

