/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 */
import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;

public class iv
implements io<IntegerArgumentType, a> {
    @Override
    public void a(a $$0, vw $$1) {
        boolean $$2 = $$0.b != Integer.MIN_VALUE;
        boolean $$3 = $$0.c != Integer.MAX_VALUE;
        $$1.k(iq.a($$2, $$3));
        if ($$2) {
            $$1.p($$0.b);
        }
        if ($$3) {
            $$1.p($$0.c);
        }
    }

    @Override
    public a a(vw $$0) {
        byte $$1 = $$0.readByte();
        int $$2 = iq.a($$1) ? $$0.readInt() : Integer.MIN_VALUE;
        int $$3 = iq.b($$1) ? $$0.readInt() : Integer.MAX_VALUE;
        return new a($$2, $$3);
    }

    @Override
    public void a(a $$0, JsonObject $$1) {
        if ($$0.b != Integer.MIN_VALUE) {
            $$1.addProperty("min", (Number)$$0.b);
        }
        if ($$0.c != Integer.MAX_VALUE) {
            $$1.addProperty("max", (Number)$$0.c);
        }
    }

    @Override
    public a a(IntegerArgumentType $$0) {
        return new a($$0.getMinimum(), $$0.getMaximum());
    }

    @Override
    public /* synthetic */ io.a b(vw vw2) {
        return this.a(vw2);
    }

    public final class a
    implements io.a<IntegerArgumentType> {
        final int b;
        final int c;

        a(int $$1, int $$2) {
            this.b = $$1;
            this.c = $$2;
        }

        public IntegerArgumentType a(ep $$0) {
            return IntegerArgumentType.integer((int)this.b, (int)this.c);
        }

        @Override
        public io<IntegerArgumentType, ?> a() {
            return iv.this;
        }

        @Override
        public /* synthetic */ ArgumentType b(ep ep2) {
            return this.a(ep2);
        }
    }
}

