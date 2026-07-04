/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.UUID;

public class aog {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("serverpack").requires($$0 -> $$0.c(2))).then(eu.a("push").then(((RequiredArgumentBuilder)eu.a("url", StringArgumentType.string()).then(((RequiredArgumentBuilder)eu.a("uuid", gj.a()).then(eu.a("hash", StringArgumentType.word()).executes($$0 -> aog.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"url"), Optional.of(gj.a((CommandContext<et>)$$0, "uuid")), Optional.of(StringArgumentType.getString((CommandContext)$$0, (String)"hash")))))).executes($$0 -> aog.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"url"), Optional.of(gj.a((CommandContext<et>)$$0, "uuid")), Optional.empty())))).executes($$0 -> aog.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"url"), Optional.empty(), Optional.empty()))))).then(eu.a("pop").then(eu.a("uuid", gj.a()).executes($$0 -> aog.a((et)$$0.getSource(), gj.a((CommandContext<et>)$$0, "uuid"))))));
    }

    private static void a(et $$0, zg<?> $$12) {
        $$0.l().ai().e().forEach($$1 -> $$1.a($$12));
    }

    private static int a(et $$0, String $$1, Optional<UUID> $$2, Optional<String> $$3) {
        UUID $$4 = $$2.orElseGet(() -> UUID.nameUUIDFromBytes($$1.getBytes(StandardCharsets.UTF_8)));
        String $$5 = $$3.orElse("");
        zt $$6 = new zt($$4, $$1, $$5, false, null);
        aog.a($$0, $$6);
        return 0;
    }

    private static int a(et $$0, UUID $$1) {
        zs $$2 = new zs(Optional.of($$1));
        aog.a($$0, $$2);
        return 0;
    }
}

