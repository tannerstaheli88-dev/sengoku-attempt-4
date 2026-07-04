/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;

public class fdf
extends fdc {
    private static final Logger e = LogUtils.getLogger();
    public List<fde> a;
    public int b;
    public int c;
    public int d;

    public fdf() {
    }

    public fdf(int $$0) {
        this.a = Collections.emptyList();
        this.b = 0;
        this.c = $$0;
        this.d = -1;
    }

    public boolean a() {
        return this.b * this.c >= this.d && this.b > 0 && this.d > 0 && this.c > 0;
    }

    public static fdf a(String $$0) {
        fdf $$1 = new fdf();
        $$1.a = Lists.newArrayList();
        try {
            JsonParser $$2 = new JsonParser();
            JsonObject $$3 = $$2.parse($$0).getAsJsonObject();
            if ($$3.get("templates").isJsonArray()) {
                Iterator $$4 = $$3.get("templates").getAsJsonArray().iterator();
                while ($$4.hasNext()) {
                    $$1.a.add(fde.a(((JsonElement)$$4.next()).getAsJsonObject()));
                }
            }
            $$1.b = fez.a("page", $$3, 0);
            $$1.c = fez.a("size", $$3, 0);
            $$1.d = fez.a("total", $$3, 0);
        }
        catch (Exception $$5) {
            e.error("Could not parse WorldTemplatePaginatedList: {}", (Object)$$5.getMessage());
        }
        return $$1;
    }
}

