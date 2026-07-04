/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 */
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.apache.commons.lang3.ArrayUtils;

public final class fad
extends Enum<fad> {
    public static final /* enum */ fad a = new fad("icons");
    public static final /* enum */ fad b = new fad("icons", "snapshot");
    private final String[] c;
    private static final /* synthetic */ fad[] d;

    public static fad[] values() {
        return (fad[])d.clone();
    }

    public static fad valueOf(String $$0) {
        return Enum.valueOf(fad.class, $$0);
    }

    private fad(String ... $$0) {
        this.c = $$0;
    }

    public List<atw<InputStream>> a(asq $$0) throws IOException {
        return List.of(this.a($$0, "icon_16x16.png"), this.a($$0, "icon_32x32.png"), this.a($$0, "icon_48x48.png"), this.a($$0, "icon_128x128.png"), this.a($$0, "icon_256x256.png"));
    }

    public atw<InputStream> b(asq $$0) throws IOException {
        return this.a($$0, "minecraft.icns");
    }

    private atw<InputStream> a(asq $$0, String $$1) throws IOException {
        CharSequence[] $$2 = (String[])ArrayUtils.add((Object[])this.c, (Object)$$1);
        atw<InputStream> $$3 = $$0.a((String[])$$2);
        if ($$3 == null) {
            throw new FileNotFoundException(String.join((CharSequence)"/", $$2));
        }
        return $$3;
    }

    private static /* synthetic */ fad[] a() {
        return new fad[]{a, b};
    }

    static {
        d = fad.a();
    }
}

