/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.server.MinecraftServer;

public class amp {
    private static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("commands.difficulty.failure", $$0));

    public static void a(CommandDispatcher<et> $$02) {
        LiteralArgumentBuilder<et> $$12 = eu.a("difficulty");
        for (bqo $$2 : bqo.values()) {
            $$12.then(eu.a($$2.e()).executes($$1 -> amp.a((et)$$1.getSource(), $$2)));
        }
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)$$12.requires($$0 -> $$0.c(2))).executes($$0 -> {
            bqo $$1 = ((et)$$0.getSource()).e().al();
            ((et)$$0.getSource()).a(() -> wz.a("commands.difficulty.query", $$1.b()), false);
            return $$1.a();
        }));
    }

    public static int a(et $$0, bqo $$1) throws CommandSyntaxException {
        MinecraftServer $$2 = $$0.l();
        if ($$2.bb().q() == $$1) {
            throw a.create((Object)$$1.e());
        }
        $$2.a($$1, true);
        $$0.a(() -> wz.a("commands.difficulty.success", $$1.b()), true);
        return 0;
    }
}

