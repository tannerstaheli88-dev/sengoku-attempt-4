/*
 * Decompiled with CFR 0.152.
 */
public interface dwg {
    public void a(Throwable var1, dws var2, dcd var3);

    public void b(Throwable var1, dws var2, dcd var3);

    public static z a(dcd $$0, dcd $$1) {
        o $$2 = o.a(new IllegalStateException("Retrieved chunk position " + String.valueOf($$0) + " does not match requested " + String.valueOf($$1)), "Chunk found in invalid location");
        p $$3 = $$2.a("Misplaced Chunk");
        $$3.a("Stored Position", $$0::toString);
        return new z($$2);
    }

    default public void a(dcd $$0, dcd $$1, dws $$2) {
        this.a(dwg.a($$0, $$1), $$2, $$1);
    }
}

