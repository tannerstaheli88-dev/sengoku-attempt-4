/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.context.ContextChain
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import javax.annotation.Nullable;

public interface hp<T> {
    public void a(T var1, ContextChain<T> var2, hn var3, ht<T> var4);

    public static abstract class b<T extends ev<T>>
    implements hp<T> {
        @Override
        public final void a(T $$0, ContextChain<T> $$1, hn $$2, ht<T> $$3) {
            try {
                this.b($$0, $$1, $$2, $$3);
            }
            catch (CommandSyntaxException $$4) {
                this.a($$4, $$0, $$2, $$3.a());
                $$0.p().onFailure();
            }
        }

        protected void a(CommandSyntaxException $$0, T $$1, hn $$2, @Nullable hv $$3) {
            $$1.a($$0, $$2.a(), $$3);
        }

        protected abstract void b(T var1, ContextChain<T> var2, hn var3, ht<T> var4) throws CommandSyntaxException;
    }

    public static interface a<T>
    extends Command<T>,
    hp<T> {
        default public int run(CommandContext<T> $$0) throws CommandSyntaxException {
            throw new UnsupportedOperationException("This function should not run");
        }
    }
}

