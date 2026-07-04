/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
import org.joml.Matrix4f;

public interface fqn {
    public static fqn a(aya $$0) {
        return new fqm($$0);
    }

    public static fqn a(csa $$0) {
        if ($$0 instanceof crz) {
            crz $$1 = (crz)$$0;
            return new fql($$1.a());
        }
        if ($$0 instanceof fqk.a) {
            fqk.a $$2 = (fqk.a)$$0;
            return new fqk($$2);
        }
        throw new IllegalArgumentException("Unknown TooltipComponent");
    }

    public int a();

    public int a(fhx var1);

    default public void a(fhx $$0, int $$1, int $$2, Matrix4f $$3, gez.a $$4) {
    }

    default public void a(fhx $$0, int $$1, int $$2, fhz $$3) {
    }
}

