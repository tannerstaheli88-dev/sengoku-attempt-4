/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

public final class gan
extends Enum<gan> {
    public static final /* enum */ gan a = new gan("chat");
    public static final /* enum */ gan b = new gan("skin");
    public static final /* enum */ gan c = new gan("username");
    private final String d;
    private static final /* synthetic */ gan[] e;

    public static gan[] values() {
        return (gan[])e.clone();
    }

    public static gan valueOf(String $$0) {
        return Enum.valueOf(gan.class, $$0);
    }

    private gan(String $$0) {
        this.d = $$0.toUpperCase(Locale.ROOT);
    }

    public String a() {
        return this.d;
    }

    private static /* synthetic */ gan[] b() {
        return new gan[]{a, b, c};
    }

    static {
        e = gan.b();
    }
}

