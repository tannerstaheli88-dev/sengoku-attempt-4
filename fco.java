/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fco {
    static final Logger a = LogUtils.getLogger();
    private static final String b = "notificationUuid";
    private static final String c = "dismissable";
    private static final String d = "seen";
    private static final String e = "type";
    private static final String f = "visitUrl";
    private static final String g = "infoPopup";
    static final wz h = wz.c("mco.notification.visitUrl.buttonText.default");
    final UUID i;
    final boolean j;
    final boolean k;
    final String l;

    fco(UUID $$0, boolean $$1, boolean $$2, String $$3) {
        this.i = $$0;
        this.j = $$1;
        this.k = $$2;
        this.l = $$3;
    }

    public boolean a() {
        return this.k;
    }

    public boolean b() {
        return this.j;
    }

    public UUID c() {
        return this.i;
    }

    public static List<fco> a(String $$0) {
        ArrayList<fco> $$1 = new ArrayList<fco>();
        try {
            JsonArray $$2 = JsonParser.parseString((String)$$0).getAsJsonObject().get("notifications").getAsJsonArray();
            for (JsonElement $$3 : $$2) {
                $$1.add(fco.a($$3.getAsJsonObject()));
            }
        }
        catch (Exception $$4) {
            a.error("Could not parse list of RealmsNotifications", (Throwable)$$4);
        }
        return $$1;
    }

    private static fco a(JsonObject $$0) {
        UUID $$1 = fez.a(b, $$0, null);
        if ($$1 == null) {
            throw new IllegalStateException("Missing required property notificationUuid");
        }
        boolean $$2 = fez.a(c, $$0, true);
        boolean $$3 = fez.a(d, $$0, false);
        String $$4 = fez.a(e, $$0);
        fco $$5 = new fco($$1, $$2, $$3, $$4);
        return switch ($$4) {
            case f -> fco$c.a($$5, $$0);
            case g -> fco$a.a($$5, $$0);
            default -> $$5;
        };
    }

    public static class c
    extends fco {
        private static final String a = "url";
        private static final String b = "buttonText";
        private static final String c = "message";
        private final String d;
        private final fct e;
        private final fct f;

        private c(fco $$0, String $$1, fct $$2, fct $$3) {
            super($$0.i, $$0.j, $$0.k, $$0.l);
            this.d = $$1;
            this.e = $$2;
            this.f = $$3;
        }

        public static c a(fco $$0, JsonObject $$1) {
            String $$2 = fez.a(a, $$1);
            fct $$3 = fez.a(b, $$1, fct::a);
            fct $$4 = fez.a(c, $$1, fct::a);
            return new c($$0, $$2, $$3, $$4);
        }

        public wz d() {
            return this.f.a(wz.c("mco.notification.visitUrl.message.default"));
        }

        public fim a(fod $$0) {
            wz $$1 = this.e.a(h);
            return fim.a($$1, fna.b($$0, this.d)).a();
        }
    }

    public static class a
    extends fco {
        private static final String a = "title";
        private static final String b = "message";
        private static final String c = "image";
        private static final String d = "urlButton";
        private final fct e;
        private final fct f;
        private final akr g;
        @Nullable
        private final b h;

        private a(fco $$0, fct $$1, fct $$2, akr $$3, @Nullable b $$4) {
            super($$0.i, $$0.j, $$0.k, $$0.l);
            this.e = $$1;
            this.f = $$2;
            this.g = $$3;
            this.h = $$4;
        }

        public static a a(fco $$0, JsonObject $$1) {
            fct $$2 = fez.a(a, $$1, fct::a);
            fct $$3 = fez.a(b, $$1, fct::a);
            akr $$4 = akr.a(fez.a(c, $$1));
            b $$5 = fez.b(d, $$1, b::a);
            return new a($$0, $$2, $$3, $$4, $$5);
        }

        @Nullable
        public fjo a(fod $$0, Consumer<UUID> $$12) {
            wz $$22 = this.e.a();
            if ($$22 == null) {
                a.warn("Realms info popup had title with no available translation: {}", (Object)this.e);
                return null;
            }
            fjo.a $$3 = new fjo.a($$0, $$22).a(this.g).a(this.f.a(wy.a));
            if (this.h != null) {
                $$3.a(this.h.b.a(h), (fjo $$2) -> {
                    fgo $$32 = fgo.Q();
                    $$32.a(new fna($$3 -> {
                        if ($$3) {
                            ad.k().a(this.h.a);
                            $$32.a($$0);
                        } else {
                            $$32.a((fod)$$2);
                        }
                    }, this.h.a, true));
                    $$12.accept(this.c());
                });
            }
            $$3.a(wy.h, (fjo $$1) -> {
                $$1.d();
                $$12.accept(this.c());
            });
            $$3.a(() -> $$12.accept(this.c()));
            return $$3.a();
        }
    }

    static final class b
    extends Record {
        final String a;
        final fct b;
        private static final String c = "url";
        private static final String d = "urlText";

        private b(String $$0, fct $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        public static b a(JsonObject $$0) {
            String $$1 = fez.a(c, $$0);
            fct $$2 = fez.a(d, $$0, fct::a);
            return new b($$1, $$2);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "url;urlText", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "url;urlText", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "url;urlText", "a", "b"}, this, $$0);
        }

        public String a() {
            return this.a;
        }

        public fct b() {
            return this.b;
        }
    }
}

