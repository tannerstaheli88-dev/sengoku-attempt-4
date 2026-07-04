/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ane {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.jfr.start.failed"));
    private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("commands.jfr.dump.failed", $$0));

    private ane() {
    }

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("jfr").requires($$0 -> $$0.c(4))).then(eu.a("start").executes($$0 -> ane.a((et)$$0.getSource())))).then(eu.a("stop").executes($$0 -> ane.b((et)$$0.getSource()))));
    }

    private static int a(et $$0) throws CommandSyntaxException {
        bnj $$1 = bnj.a($$0.l());
        if (!bnl.f.a($$1)) {
            throw a.create();
        }
        $$0.a(() -> wz.c("commands.jfr.started"), false);
        return 1;
    }

    private static int b(et $$0) throws CommandSyntaxException {
        try {
            Path $$12 = Paths.get(".", new String[0]).relativize(bnl.f.b().normalize());
            Path $$2 = !$$0.l().r() || ab.aV ? $$12.toAbsolutePath() : $$12;
            xn $$3 = wz.b($$12.toString()).a(n.t).a($$1 -> $$1.a(new wx(wx.a.f, $$2.toString())).a(new xf(xf.a.a, wz.c("chat.copy.click"))));
            $$0.a(() -> wz.a("commands.jfr.stopped", $$3), false);
            return 1;
        }
        catch (Throwable $$4) {
            throw b.create((Object)$$4.getMessage());
        }
    }
}

