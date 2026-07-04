/*
 * Decompiled with CFR 0.152.
 */
public class gdb
extends gbf {
    protected gdb(fzf $$0, double $$1, double $$2, double $$3, double $$4, double $$5, double $$6, float $$7, gdi $$8) {
        super($$0, $$1, $$2, $$3, 0.1f, 0.1f, 0.1f, $$4, $$5, $$6, $$7, $$8, 0.3f, 8, -0.1f, true);
    }

    public static class a
    implements gcq<lq> {
        private final gdi a;

        public a(gdi $$0) {
            this.a = $$0;
        }

        public gcn a(lq $$0, fzf $$1, double $$2, double $$3, double $$4, double $$5, double $$6, double $$7) {
            return new gdb($$1, $$2, $$3, $$4, $$5, $$6, $$7, 1.0f, this.a);
        }

        @Override
        public /* synthetic */ gcn createParticle(lk lk2, fzf fzf2, double d2, double d3, double d4, double d5, double d6, double d7) {
            return this.a((lq)lk2, fzf2, d2, d3, d4, d5, d6, d7);
        }
    }
}

