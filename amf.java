/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Predicate;

public class amf {
    private static final DynamicCommandExceptionType a = new DynamicCommandExceptionType($$0 -> wz.b("clear.failed.single", $$0));
    private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("clear.failed.multiple", $$0));

    public static void a(CommandDispatcher<et> $$03, ep $$1) {
        $$03.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("clear").requires($$0 -> $$0.c(2))).executes($$02 -> amf.a((et)$$02.getSource(), Collections.singleton(((et)$$02.getSource()).h()), $$0 -> true))).then(((RequiredArgumentBuilder)eu.a("targets", fg.d()).executes($$02 -> amf.a((et)$$02.getSource(), fg.f((CommandContext<et>)$$02, "targets"), $$0 -> true))).then(((RequiredArgumentBuilder)eu.a("item", hf.a($$1)).executes($$0 -> amf.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), hf.a((CommandContext<et>)$$0, "item")))).then(eu.a("maxCount", IntegerArgumentType.integer((int)0)).executes($$0 -> amf.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), hf.a((CommandContext<et>)$$0, "item"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"maxCount")))))));
    }

    private static int a(et $$0, Collection<aqv> $$1, Predicate<cuq> $$2) throws CommandSyntaxException {
        return amf.a($$0, $$1, $$2, -1);
    }

    private static int a(et $$0, Collection<aqv> $$1, Predicate<cuq> $$2, int $$3) throws CommandSyntaxException {
        int $$4 = 0;
        for (aqv $$5 : $$1) {
            $$4 += $$5.fY().a($$2, $$3, $$5.cc.r());
            $$5.cd.d();
            $$5.cc.a($$5.fY());
        }
        if ($$4 == 0) {
            if ($$1.size() == 1) {
                throw a.create((Object)$$1.iterator().next().ah());
            }
            throw b.create((Object)$$1.size());
        }
        int $$6 = $$4;
        if ($$3 == 0) {
            if ($$1.size() == 1) {
                $$0.a(() -> wz.a("commands.clear.test.single", $$6, ((aqv)$$1.iterator().next()).S_()), true);
            } else {
                $$0.a(() -> wz.a("commands.clear.test.multiple", $$6, $$1.size()), true);
            }
        } else if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.clear.success.single", $$6, ((aqv)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.clear.success.multiple", $$6, $$1.size()), true);
        }
        return $$4;
    }
}

