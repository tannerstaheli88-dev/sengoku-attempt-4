/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  javax.annotation.Nullable
 */
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Objects;
import javax.annotation.Nullable;

public class fct {
    private static final String a = "translationKey";
    private static final String b = "args";
    private final String c;
    @Nullable
    private final String[] d;

    private fct(String $$0, @Nullable String[] $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    public wz a(wz $$0) {
        return Objects.requireNonNullElse(this.a(), $$0);
    }

    @Nullable
    public wz a() {
        if (!grr.a(this.c)) {
            return null;
        }
        if (this.d == null) {
            return wz.c(this.c);
        }
        return wz.a(this.c, this.d);
    }

    public static fct a(JsonObject $$0) {
        String[] $$5;
        String $$1 = fez.a(a, $$0);
        JsonElement $$2 = $$0.get(b);
        if ($$2 == null || $$2.isJsonNull()) {
            Object $$3 = null;
        } else {
            JsonArray $$4 = $$2.getAsJsonArray();
            $$5 = new String[$$4.size()];
            for (int $$6 = 0; $$6 < $$4.size(); ++$$6) {
                $$5[$$6] = $$4.get($$6).getAsString();
            }
        }
        return new fct($$1, $$5);
    }

    public String toString() {
        return this.c;
    }
}

