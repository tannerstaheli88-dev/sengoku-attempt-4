/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.LongArgumentType
 */
import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.LongArgumentType;

public class iw
implements io<LongArgumentType, a> {
    @Override
    public void a(a $$0, vw $$1) {
        boolean $$2 = $$0.b != Long.MIN_VALUE;
        boolean $$3 = $$0.c != Long.MAX_VALUE;
        $$1.k(iq.a($$2, $$3));
        if ($$2) {
            $$1.b($$0.b);
        }
        if ($$3) {
            $$1.b($$0.c);
        }
    }

    @Override
    public a a(vw $$0) {
        byte $$1 = $$0.readByte();
        long $$2 = iq.a($$1) ? $$0.readLong() : Long.MIN_VALUE;
        long $$3 = iq.b($$1) ? $$0.readLong() : Long.MAX_VALUE;
        return new a($$2, $$3);
    }

    @Override
    public void a(a $$0, JsonObject $$1) {
        if ($$0.b != Long.MIN_VALUE) {
            $$1.addProperty("min", (Number)$$0.b);
        }
        if ($$0.c != Long.MAX_VALUE) {
            $$1.addProperty("max", (Number)$$0.c);
        }
    }

    @Override
    public a a(LongArgumentType $$0) {
        return new a($$0.getMinimum(), $$0.getMaximum());
    }

    @Override
    public /* synthetic */ io.a b(vw vw2) {
        return this.a(vw2);
    }

    public final class a
    implements io.a<LongArgumentType> {
        final long b;
        final long c;

        a(long $$1, long $$2) {
            this.b = $$1;
            this.c = $$2;
        }

        public LongArgumentType a(ep $$0) {
            return LongArgumentType.longArg((long)this.b, (long)this.c);
        }

        @Override
        public io<LongArgumentType, ?> a() {
            return iw.this;
        }

        @Override
        public /* synthetic */ ArgumentType b(ep ep2) {
            return this.a(ep2);
        }
    }
}

