/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;

public class gre
extends auj<int[]> {
    private static final akr a = akr.b("textures/colormap/foliage.png");

    protected int[] a(aue $$0, bnf $$1) {
        try {
            return grh.a($$0, a);
        }
        catch (IOException $$2) {
            throw new IllegalStateException("Failed to load foliage color texture", $$2);
        }
    }

    @Override
    protected void a(int[] $$0, aue $$1, bnf $$2) {
        dcq.a($$0);
    }

    @Override
    protected /* synthetic */ Object b(aue aue2, bnf bnf2) {
        return this.a(aue2, bnf2);
    }
}

