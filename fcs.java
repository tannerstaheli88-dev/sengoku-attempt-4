/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  com.mojang.authlib.yggdrasil.ProfileResult
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.slf4j.Logger;

public class fcs
extends fdc {
    private static final Logger b = LogUtils.getLogger();
    public Map<Long, List<ProfileResult>> a = Map.of();

    public static fcs a(String $$0) {
        fcs $$1 = new fcs();
        ImmutableMap.Builder $$2 = ImmutableMap.builder();
        try {
            JsonObject $$3 = aye.a($$0);
            if (aye.d($$3, "lists")) {
                JsonArray $$4 = $$3.getAsJsonArray("lists");
                for (JsonElement $$5 : $$4) {
                    ArrayList $$11;
                    JsonObject $$6 = $$5.getAsJsonObject();
                    String $$7 = fez.b("playerList", $$6, null);
                    if ($$7 != null) {
                        JsonElement $$8 = JsonParser.parseString((String)$$7);
                        if ($$8.isJsonArray()) {
                            List<ProfileResult> $$9 = fcs.a($$8.getAsJsonArray());
                        } else {
                            ArrayList $$10 = Lists.newArrayList();
                        }
                    } else {
                        $$11 = Lists.newArrayList();
                    }
                    $$2.put((Object)fez.a("serverId", $$6, -1L), (Object)$$11);
                }
            }
        }
        catch (Exception $$12) {
            b.error("Could not parse RealmsServerPlayerLists: {}", (Object)$$12.getMessage());
        }
        $$1.a = $$2.build();
        return $$1;
    }

    private static List<ProfileResult> a(JsonArray $$0) {
        ArrayList<ProfileResult> $$1 = new ArrayList<ProfileResult>($$0.size());
        MinecraftSessionService $$2 = fgo.Q().al();
        for (JsonElement $$3 : $$0) {
            UUID $$4;
            if (!$$3.isJsonObject() || ($$4 = fez.a("playerId", $$3.getAsJsonObject(), null)) == null || fgo.Q().b($$4)) continue;
            try {
                ProfileResult $$5 = $$2.fetchProfile($$4, false);
                if ($$5 == null) continue;
                $$1.add($$5);
            }
            catch (Exception $$6) {
                b.error("Could not get name for {}", (Object)$$4, (Object)$$6);
            }
        }
        return $$1;
    }

    public List<ProfileResult> a(long $$0) {
        List<ProfileResult> $$1 = this.a.get($$0);
        if ($$1 != null) {
            return $$1;
        }
        return List.of();
    }
}

