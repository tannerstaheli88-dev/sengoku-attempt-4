/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.serialization.Codec
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.Codec;
import java.util.Collection;
import java.util.List;
import javax.annotation.Nullable;

public class fv<T>
implements ArgumentType<jm<T>> {
    private static final Collection<String> b = List.of("foo", "foo:bar", "012", "{}", "true");
    public static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("argument.resource_or_id.failed_to_parse", $$0));
    private static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("argument.resource_or_id.invalid"));
    private final jo.a d;
    private final boolean e;
    private final Codec<jm<T>> f;

    protected fv(ep $$0, akq<jz<T>> $$1, Codec<jm<T>> $$2) {
        this.d = $$0;
        this.e = $$0.a($$1).isPresent();
        this.f = $$2;
    }

    public static c a(ep $$0) {
        return new c($$0);
    }

    public static jm<erw> a(CommandContext<et> $$0, String $$1) throws CommandSyntaxException {
        return fv.d($$0, $$1);
    }

    public static a b(ep $$0) {
        return new a($$0);
    }

    public static jm<etf> b(CommandContext<et> $$0, String $$1) {
        return fv.d($$0, $$1);
    }

    public static b c(ep $$0) {
        return new b($$0);
    }

    public static jm<evc> c(CommandContext<et> $$0, String $$1) {
        return fv.d($$0, $$1);
    }

    private static <T> jm<T> d(CommandContext<et> $$0, String $$1) {
        return (jm)$$0.getArgument($$1, jm.class);
    }

    @Nullable
    public jm<T> a(StringReader $$0) throws CommandSyntaxException {
        uy $$12 = fv.b($$0);
        if (!this.e) {
            return null;
        }
        akp<uy> $$2 = this.d.a(up.a);
        return (jm)this.f.parse($$2, (Object)$$12).getOrThrow($$1 -> a.createWithContext((ImmutableStringReader)$$0, $$1));
    }

    @VisibleForTesting
    static uy b(StringReader $$0) throws CommandSyntaxException {
        int $$1 = $$0.getCursor();
        uy $$2 = new uz($$0).d();
        if (fv.c($$0)) {
            return $$2;
        }
        $$0.setCursor($$1);
        akr $$3 = akr.a($$0);
        if (fv.c($$0)) {
            return uw.a($$3.toString());
        }
        $$0.setCursor($$1);
        throw c.createWithContext((ImmutableStringReader)$$0);
    }

    private static boolean c(StringReader $$0) {
        return !$$0.canRead() || $$0.peek() == ' ';
    }

    public Collection<String> getExamples() {
        return b;
    }

    @Nullable
    public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
        return this.a(stringReader);
    }

    public static class c
    extends fv<erw> {
        protected c(ep $$0) {
            super($$0, lu.bc, erw.e);
        }

        @Override
        @Nullable
        public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
            return super.a(stringReader);
        }
    }

    public static class a
    extends fv<etf> {
        protected a(ep $$0) {
            super($$0, lu.bd, eth.d);
        }

        @Override
        @Nullable
        public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
            return super.a(stringReader);
        }
    }

    public static class b
    extends fv<evc> {
        protected b(ep $$0) {
            super($$0, lu.be, evc.f);
        }

        @Override
        @Nullable
        public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
            return super.a(stringReader);
        }
    }
}

