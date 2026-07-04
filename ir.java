/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.arguments.ArgumentType
 */
import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.ArgumentType;
import java.util.function.Function;
import java.util.function.Supplier;

public class ir<A extends ArgumentType<?>>
implements io<A, a> {
    private final a a;

    private ir(Function<ep, A> $$0) {
        this.a = new a($$0);
    }

    public static <T extends ArgumentType<?>> ir<T> a(Supplier<T> $$0) {
        return new ir<ArgumentType>($$1 -> (ArgumentType)$$0.get());
    }

    public static <T extends ArgumentType<?>> ir<T> a(Function<ep, T> $$0) {
        return new ir<T>($$0);
    }

    @Override
    public void a(a $$0, vw $$1) {
    }

    @Override
    public void a(a $$0, JsonObject $$1) {
    }

    @Override
    public a a(vw $$0) {
        return this.a;
    }

    public a b(A $$0) {
        return this.a;
    }

    @Override
    public /* synthetic */ io.a a(ArgumentType argumentType) {
        return this.b(argumentType);
    }

    @Override
    public /* synthetic */ io.a b(vw vw2) {
        return this.a(vw2);
    }

    public final class a
    implements io.a<A> {
        private final Function<ep, A> b;

        public a(Function<ep, A> $$1) {
            this.b = $$1;
        }

        @Override
        public A b(ep $$0) {
            return (ArgumentType)this.b.apply($$0);
        }

        @Override
        public io<A, ?> a() {
            return ir.this;
        }
    }
}

