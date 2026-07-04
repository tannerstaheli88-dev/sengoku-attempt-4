/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface ol {
    public static final akr a = akr.b("recipes/root");

    public ol a(String var1, ao<?> var2);

    public ol a(@Nullable String var1);

    public cul a();

    public void a(on var1, akr var2);

    default public void a(on $$0) {
        this.a($$0, ol.a(this.a()));
    }

    default public void a(on $$0, String $$1) {
        akr $$2 = ol.a(this.a());
        akr $$3 = akr.a($$1);
        if ($$3.equals($$2)) {
            throw new IllegalStateException("Recipe " + $$1 + " should remove its 'save' argument as it is equal to default one");
        }
        this.a($$0, $$3);
    }

    public static akr a(dcv $$0) {
        return lt.g.b($$0.r());
    }

    public static cyo a(om $$0) {
        return switch ($$0) {
            case om.a -> cyo.a;
            case om.e, om.f -> cyo.c;
            case om.c -> cyo.b;
            default -> cyo.d;
        };
    }
}

