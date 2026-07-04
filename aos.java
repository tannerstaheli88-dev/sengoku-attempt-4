/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 */
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class aos {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.team.add.duplicate"));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.team.empty.unchanged"));
    private static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("commands.team.option.name.unchanged"));
    private static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("commands.team.option.color.unchanged"));
    private static final SimpleCommandExceptionType e = new SimpleCommandExceptionType((Message)wz.c("commands.team.option.friendlyfire.alreadyEnabled"));
    private static final SimpleCommandExceptionType f = new SimpleCommandExceptionType((Message)wz.c("commands.team.option.friendlyfire.alreadyDisabled"));
    private static final SimpleCommandExceptionType g = new SimpleCommandExceptionType((Message)wz.c("commands.team.option.seeFriendlyInvisibles.alreadyEnabled"));
    private static final SimpleCommandExceptionType h = new SimpleCommandExceptionType((Message)wz.c("commands.team.option.seeFriendlyInvisibles.alreadyDisabled"));
    private static final SimpleCommandExceptionType i = new SimpleCommandExceptionType((Message)wz.c("commands.team.option.nametagVisibility.unchanged"));
    private static final SimpleCommandExceptionType j = new SimpleCommandExceptionType((Message)wz.c("commands.team.option.deathMessageVisibility.unchanged"));
    private static final SimpleCommandExceptionType k = new SimpleCommandExceptionType((Message)wz.c("commands.team.option.collisionRule.unchanged"));

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("team").requires($$0 -> $$0.c(2))).then(((LiteralArgumentBuilder)eu.a("list").executes($$0 -> aos.a((et)$$0.getSource()))).then(eu.a("team", gf.a()).executes($$0 -> aos.c((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team")))))).then(eu.a("add").then(((RequiredArgumentBuilder)eu.a("team", StringArgumentType.word()).executes($$0 -> aos.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"team")))).then(eu.a("displayName", fc.a($$1)).executes($$0 -> aos.a((et)$$0.getSource(), StringArgumentType.getString((CommandContext)$$0, (String)"team"), fc.a((CommandContext<et>)$$0, "displayName"))))))).then(eu.a("remove").then(eu.a("team", gf.a()).executes($$0 -> aos.b((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team")))))).then(eu.a("empty").then(eu.a("team", gf.a()).executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team")))))).then(eu.a("join").then(((RequiredArgumentBuilder)eu.a("team", gf.a()).executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), Collections.singleton(((et)$$0.getSource()).g())))).then(eu.a("members", fy.b()).suggests(fy.a).executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), fy.c((CommandContext<et>)$$0, "members"))))))).then(eu.a("leave").then(eu.a("members", fy.b()).suggests(fy.a).executes($$0 -> aos.a((et)$$0.getSource(), fy.c((CommandContext<et>)$$0, "members")))))).then(eu.a("modify").then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("team", gf.a()).then(eu.a("displayName").then(eu.a("displayName", fc.a($$1)).executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), fc.a((CommandContext<et>)$$0, "displayName")))))).then(eu.a("color").then(eu.a("value", fb.a()).executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), fb.a((CommandContext<et>)$$0, "value")))))).then(eu.a("friendlyFire").then(eu.a("allowed", BoolArgumentType.bool()).executes($$0 -> aos.b((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), BoolArgumentType.getBool((CommandContext)$$0, (String)"allowed")))))).then(eu.a("seeFriendlyInvisibles").then(eu.a("allowed", BoolArgumentType.bool()).executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), BoolArgumentType.getBool((CommandContext)$$0, (String)"allowed")))))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("nametagVisibility").then(eu.a("never").executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.b.b)))).then(eu.a("hideForOtherTeams").executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.b.c)))).then(eu.a("hideForOwnTeam").executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.b.d)))).then(eu.a("always").executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.b.a))))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("deathMessageVisibility").then(eu.a("never").executes($$0 -> aos.b((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.b.b)))).then(eu.a("hideForOtherTeams").executes($$0 -> aos.b((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.b.c)))).then(eu.a("hideForOwnTeam").executes($$0 -> aos.b((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.b.d)))).then(eu.a("always").executes($$0 -> aos.b((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.b.a))))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("collisionRule").then(eu.a("never").executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.a.b)))).then(eu.a("pushOwnTeam").executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.a.d)))).then(eu.a("pushOtherTeams").executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.a.c)))).then(eu.a("always").executes($$0 -> aos.a((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), eyi.a.a))))).then(eu.a("prefix").then(eu.a("prefix", fc.a($$1)).executes($$0 -> aos.b((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), fc.a((CommandContext<et>)$$0, "prefix")))))).then(eu.a("suffix").then(eu.a("suffix", fc.a($$1)).executes($$0 -> aos.c((et)$$0.getSource(), gf.a((CommandContext<et>)$$0, "team"), fc.a((CommandContext<et>)$$0, "suffix"))))))));
    }

    private static wz a(Collection<eyf> $$0) {
        return $$0.iterator().next().gY();
    }

    private static int a(et $$0, Collection<eyf> $$1) {
        alk $$2 = $$0.l().aK();
        for (eyf $$3 : $$1) {
            $$2.d($$3.cB());
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.team.leave.success.single", aos.a($$1)), true);
        } else {
            $$0.a(() -> wz.a("commands.team.leave.success.multiple", $$1.size()), true);
        }
        return $$1.size();
    }

    private static int a(et $$0, eyb $$1, Collection<eyf> $$2) {
        alk $$3 = $$0.l().aK();
        for (eyf $$4 : $$2) {
            ((eyg)$$3).a($$4.cB(), $$1);
        }
        if ($$2.size() == 1) {
            $$0.a(() -> wz.a("commands.team.join.success.single", aos.a($$2), $$1.d()), true);
        } else {
            $$0.a(() -> wz.a("commands.team.join.success.multiple", $$2.size(), $$1.d()), true);
        }
        return $$2.size();
    }

    private static int a(et $$0, eyb $$1, eyi.b $$2) throws CommandSyntaxException {
        if ($$1.j() == $$2) {
            throw i.create();
        }
        $$1.a($$2);
        $$0.a(() -> wz.a("commands.team.option.nametagVisibility.success", $$1.d(), $$2.b()), true);
        return 0;
    }

    private static int b(et $$0, eyb $$1, eyi.b $$2) throws CommandSyntaxException {
        if ($$1.k() == $$2) {
            throw j.create();
        }
        $$1.b($$2);
        $$0.a(() -> wz.a("commands.team.option.deathMessageVisibility.success", $$1.d(), $$2.b()), true);
        return 0;
    }

    private static int a(et $$0, eyb $$1, eyi.a $$2) throws CommandSyntaxException {
        if ($$1.l() == $$2) {
            throw k.create();
        }
        $$1.a($$2);
        $$0.a(() -> wz.a("commands.team.option.collisionRule.success", $$1.d(), $$2.a()), true);
        return 0;
    }

    private static int a(et $$0, eyb $$1, boolean $$2) throws CommandSyntaxException {
        if ($$1.i() == $$2) {
            if ($$2) {
                throw g.create();
            }
            throw h.create();
        }
        $$1.b($$2);
        $$0.a(() -> wz.a("commands.team.option.seeFriendlyInvisibles." + ($$2 ? "enabled" : "disabled"), $$1.d()), true);
        return 0;
    }

    private static int b(et $$0, eyb $$1, boolean $$2) throws CommandSyntaxException {
        if ($$1.h() == $$2) {
            if ($$2) {
                throw e.create();
            }
            throw f.create();
        }
        $$1.a($$2);
        $$0.a(() -> wz.a("commands.team.option.friendlyfire." + ($$2 ? "enabled" : "disabled"), $$1.d()), true);
        return 0;
    }

    private static int a(et $$0, eyb $$1, wz $$2) throws CommandSyntaxException {
        if ($$1.c().equals($$2)) {
            throw c.create();
        }
        $$1.a($$2);
        $$0.a(() -> wz.a("commands.team.option.name.success", $$1.d()), true);
        return 0;
    }

    private static int a(et $$0, eyb $$1, n $$2) throws CommandSyntaxException {
        if ($$1.n() == $$2) {
            throw d.create();
        }
        $$1.a($$2);
        $$0.a(() -> wz.a("commands.team.option.color.success", $$1.d(), $$2.g()), true);
        return 0;
    }

    private static int a(et $$0, eyb $$1) throws CommandSyntaxException {
        alk $$2 = $$0.l().aK();
        ArrayList $$3 = Lists.newArrayList($$1.g());
        if ($$3.isEmpty()) {
            throw b.create();
        }
        for (String $$4 : $$3) {
            ((eyg)$$2).b($$4, $$1);
        }
        $$0.a(() -> wz.a("commands.team.empty.success", $$3.size(), $$1.d()), true);
        return $$3.size();
    }

    private static int b(et $$0, eyb $$1) {
        alk $$2 = $$0.l().aK();
        $$2.d($$1);
        $$0.a(() -> wz.a("commands.team.remove.success", $$1.d()), true);
        return $$2.g().size();
    }

    private static int a(et $$0, String $$1) throws CommandSyntaxException {
        return aos.a($$0, $$1, (wz)wz.b($$1));
    }

    private static int a(et $$0, String $$1, wz $$2) throws CommandSyntaxException {
        alk $$3 = $$0.l().aK();
        if ($$3.b($$1) != null) {
            throw a.create();
        }
        eyb $$4 = $$3.c($$1);
        $$4.a($$2);
        $$0.a(() -> wz.a("commands.team.add.success", $$4.d()), true);
        return $$3.g().size();
    }

    private static int c(et $$0, eyb $$1) {
        Collection<String> $$2 = $$1.g();
        if ($$2.isEmpty()) {
            $$0.a(() -> wz.a("commands.team.list.members.empty", $$1.d()), false);
        } else {
            $$0.a(() -> wz.a("commands.team.list.members.success", $$1.d(), $$2.size(), xc.a($$2)), false);
        }
        return $$2.size();
    }

    private static int a(et $$0) {
        Collection<eyb> $$1 = $$0.l().aK().g();
        if ($$1.isEmpty()) {
            $$0.a(() -> wz.c("commands.team.list.teams.empty"), false);
        } else {
            $$0.a(() -> wz.a("commands.team.list.teams.success", $$1.size(), xc.b($$1, eyb::d)), false);
        }
        return $$1.size();
    }

    private static int b(et $$0, eyb $$1, wz $$2) {
        $$1.b($$2);
        $$0.a(() -> wz.a("commands.team.option.prefix.success", $$2), false);
        return 1;
    }

    private static int c(et $$0, eyb $$1, wz $$2) {
        $$1.c($$2);
        $$0.a(() -> wz.a("commands.team.option.suffix.success", $$2), false);
        return 1;
    }
}

