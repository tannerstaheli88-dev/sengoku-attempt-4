/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Locale;
import javax.annotation.Nullable;

public interface eqi {
    public static final ji[] a = new ji[]{ji.e, ji.f, ji.a, ji.b, ji.c, ji.d};

    public void a(ji var1, dtc var2, jd var3, jd var4, int var5, int var6);

    public void a(jd var1, dfy var2, jd var3);

    public void a(dtc var1, jd var2, dfy var3, jd var4, boolean var5);

    default public void a(jd $$0, dfy $$1, @Nullable ji $$2) {
        for (ji $$3 : a) {
            if ($$3 == $$2) continue;
            this.a($$0.a($$3), $$1, $$0);
        }
    }

    public static void a(dcx $$0, ji $$1, dtc $$2, jd $$3, jd $$4, int $$5, int $$6) {
        dtc $$7 = $$0.a_($$3);
        dtc $$8 = $$7.a($$1, $$2, $$0, $$3, $$4);
        dfy.a($$7, $$8, $$0, $$3, $$5, $$6);
    }

    public static void a(dcw $$0, dtc $$1, jd $$2, dfy $$3, jd $$4, boolean $$5) {
        try {
            $$1.a($$0, $$2, $$3, $$4, $$5);
        }
        catch (Throwable $$6) {
            o $$7 = o.a($$6, "Exception while updating neighbours");
            p $$8 = $$7.a("Block being updated");
            $$8.a("Source block type", () -> {
                try {
                    return String.format(Locale.ROOT, "ID #%s (%s // %s)", lt.e.b($$3), $$3.g(), $$3.getClass().getCanonicalName());
                }
                catch (Throwable $$1) {
                    return "ID #" + String.valueOf(lt.e.b($$3));
                }
            });
            p.a($$8, $$0, $$2, $$1);
            throw new z($$7);
        }
    }
}

