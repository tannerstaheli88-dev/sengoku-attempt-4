/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.ImmutableStringReader
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 */
import com.mojang.brigadier.ImmutableStringReader;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import java.util.Arrays;
import java.util.Collection;

public class fc
implements ArgumentType<wz> {
    private static final Collection<String> b = Arrays.asList("\"hello world\"", "\"\"", "\"{\"text\":\"hello world\"}", "[\"\"]");
    public static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("argument.component.invalid", $$0));
    private final jo.a c;

    private fc(jo.a $$0) {
        this.c = $$0;
    }

    public static wz a(CommandContext<et> $$0, String $$1) {
        return (wz)$$0.getArgument($$1, wz.class);
    }

    public static fc a(ep $$0) {
        return new fc($$0);
    }

    public wz a(StringReader $$0) throws CommandSyntaxException {
        try {
            return ex.a(this.c, $$0, xb.a);
        }
        catch (Exception $$1) {
            String $$2 = $$1.getCause() != null ? $$1.getCause().getMessage() : $$1.getMessage();
            throw a.createWithContext((ImmutableStringReader)$$0, (Object)$$2);
        }
    }

    public Collection<String> getExamples() {
        return b;
    }

    public /* synthetic */ Object parse(StringReader stringReader) throws CommandSyntaxException {
        return this.a(stringReader);
    }
}

