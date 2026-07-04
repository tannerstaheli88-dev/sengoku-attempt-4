/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.tree.ArgumentCommandNode
 *  com.mojang.brigadier.tree.CommandNode
 *  com.mojang.brigadier.tree.LiteralCommandNode
 *  com.mojang.brigadier.tree.RootCommandNode
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.Sets;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import com.mojang.logging.LogUtils;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import org.slf4j.Logger;

public class iq {
    private static final Logger a = LogUtils.getLogger();
    private static final byte b = 1;
    private static final byte c = 2;

    public static int a(boolean $$0, boolean $$1) {
        int $$2 = 0;
        if ($$0) {
            $$2 |= 1;
        }
        if ($$1) {
            $$2 |= 2;
        }
        return $$2;
    }

    public static boolean a(byte $$0) {
        return ($$0 & 1) != 0;
    }

    public static boolean b(byte $$0) {
        return ($$0 & 2) != 0;
    }

    private static <A extends ArgumentType<?>> void a(JsonObject $$0, io.a<A> $$1) {
        iq.a($$0, $$1.a(), $$1);
    }

    private static <A extends ArgumentType<?>, T extends io.a<A>> void a(JsonObject $$0, io<A, T> $$1, io.a<A> $$2) {
        $$1.a($$2, $$0);
    }

    private static <T extends ArgumentType<?>> void a(JsonObject $$0, T $$1) {
        io.a<T> $$2 = ip.b($$1);
        $$0.addProperty("type", "argument");
        $$0.addProperty("parser", lt.u.b($$2.a()).toString());
        JsonObject $$3 = new JsonObject();
        iq.a($$3, $$2);
        if ($$3.size() > 0) {
            $$0.add("properties", (JsonElement)$$3);
        }
    }

    public static <S> JsonObject a(CommandDispatcher<S> $$0, CommandNode<S> $$1) {
        Collection $$6;
        JsonObject $$2 = new JsonObject();
        if ($$1 instanceof RootCommandNode) {
            $$2.addProperty("type", "root");
        } else if ($$1 instanceof LiteralCommandNode) {
            $$2.addProperty("type", "literal");
        } else if ($$1 instanceof ArgumentCommandNode) {
            ArgumentCommandNode $$3 = (ArgumentCommandNode)$$1;
            iq.a($$2, $$3.getType());
        } else {
            a.error("Could not serialize node {} ({})!", $$1, $$1.getClass());
            $$2.addProperty("type", "unknown");
        }
        JsonObject $$4 = new JsonObject();
        for (CommandNode $$5 : $$1.getChildren()) {
            $$4.add($$5.getName(), (JsonElement)iq.a($$0, $$5));
        }
        if ($$4.size() > 0) {
            $$2.add("children", (JsonElement)$$4);
        }
        if ($$1.getCommand() != null) {
            $$2.addProperty("executable", Boolean.valueOf(true));
        }
        if ($$1.getRedirect() != null && !($$6 = $$0.getPath($$1.getRedirect())).isEmpty()) {
            JsonArray $$7 = new JsonArray();
            for (String $$8 : $$6) {
                $$7.add($$8);
            }
            $$2.add("redirect", (JsonElement)$$7);
        }
        return $$2;
    }

    public static <T> Set<ArgumentType<?>> a(CommandNode<T> $$0) {
        Set $$1 = Sets.newIdentityHashSet();
        HashSet $$2 = Sets.newHashSet();
        iq.a($$0, $$2, $$1);
        return $$2;
    }

    private static <T> void a(CommandNode<T> $$0, Set<ArgumentType<?>> $$1, Set<CommandNode<T>> $$22) {
        if (!$$22.add($$0)) {
            return;
        }
        if ($$0 instanceof ArgumentCommandNode) {
            ArgumentCommandNode $$3 = (ArgumentCommandNode)$$0;
            $$1.add($$3.getType());
        }
        $$0.getChildren().forEach($$2 -> iq.a($$2, $$1, $$22));
        CommandNode $$4 = $$0.getRedirect();
        if ($$4 != null) {
            iq.a($$4, $$1, $$22);
        }
    }
}

