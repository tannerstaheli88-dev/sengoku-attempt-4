/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  org.joml.Matrix4f
 */
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Objects;
import org.joml.Matrix4f;

public class fic
implements AutoCloseable {
    private static final int a = 128;
    private static final int b = 128;
    final gqm c;
    final gri d;
    private final Int2ObjectMap<a> e = new Int2ObjectOpenHashMap();

    public fic(gqm $$0, gri $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    public void a(eqr $$0, eqt $$1) {
        this.b($$0, $$1).a();
    }

    public void a(fbi $$0, gez $$1, eqr $$2, eqt $$3, boolean $$4, int $$5) {
        this.b($$2, $$3).a($$0, $$1, $$4, $$5);
    }

    private a b(eqr $$0, eqt $$12) {
        return (a)this.e.compute($$0.b(), ($$1, $$2) -> {
            if ($$2 == null) {
                return new a((int)$$1, $$12);
            }
            $$2.a($$12);
            return $$2;
        });
    }

    public void a() {
        for (a $$0 : this.e.values()) {
            $$0.close();
        }
        this.e.clear();
    }

    @Override
    public void close() {
        this.a();
    }

    class a
    implements AutoCloseable {
        private eqt b;
        private final gpy c;
        private final gfh d;
        private boolean e = true;

        a(int $$0, eqt $$1) {
            this.b = $$1;
            this.c = new gpy(128, 128, true);
            akr $$2 = fic.this.c.a("map/" + $$0, this.c);
            this.d = gfh.t($$2);
        }

        void a(eqt $$0) {
            boolean $$1 = this.b != $$0;
            this.b = $$0;
            this.e |= $$1;
        }

        public void a() {
            this.e = true;
        }

        private void b() {
            for (int $$0 = 0; $$0 < 128; ++$$0) {
                for (int $$1 = 0; $$1 < 128; ++$$1) {
                    int $$2 = $$1 + $$0 * 128;
                    this.c.e().a($$1, $$0, epi.b(this.b.g[$$2]));
                }
            }
            this.c.d();
        }

        void a(fbi $$0, gez $$1, boolean $$2, int $$3) {
            if (this.e) {
                this.b();
                this.e = false;
            }
            boolean $$4 = false;
            boolean $$5 = false;
            float $$6 = 0.0f;
            Matrix4f $$7 = $$0.c().a();
            fbm $$8 = $$1.getBuffer(this.d);
            $$8.a($$7, 0.0f, 128.0f, -0.01f).a(-1).a(0.0f, 1.0f).c($$3);
            $$8.a($$7, 128.0f, 128.0f, -0.01f).a(-1).a(1.0f, 1.0f).c($$3);
            $$8.a($$7, 128.0f, 0.0f, -0.01f).a(-1).a(1.0f, 0.0f).c($$3);
            $$8.a($$7, 0.0f, 0.0f, -0.01f).a(-1).a(0.0f, 0.0f).c($$3);
            int $$9 = 0;
            for (eqn $$10 : this.b.h()) {
                if ($$2 && !$$10.b()) continue;
                $$0.a();
                $$0.a(0.0f + (float)$$10.d() / 2.0f + 64.0f, 0.0f + (float)$$10.e() / 2.0f + 64.0f, -0.02f);
                $$0.a(a.f.rotationDegrees((float)($$10.f() * 360) / 16.0f));
                $$0.b(4.0f, 4.0f, 3.0f);
                $$0.a(-0.125f, 0.125f, 0.0f);
                Matrix4f $$11 = $$0.c().a();
                float $$12 = -0.001f;
                gql $$13 = fic.this.d.a($$10);
                float $$14 = $$13.c();
                float $$15 = $$13.g();
                float $$16 = $$13.d();
                float $$17 = $$13.h();
                fbm $$18 = $$1.getBuffer(gfh.t($$13.i()));
                $$18.a($$11, -1.0f, 1.0f, (float)$$9 * -0.001f).a(-1).a($$14, $$15).c($$3);
                $$18.a($$11, 1.0f, 1.0f, (float)$$9 * -0.001f).a(-1).a($$16, $$15).c($$3);
                $$18.a($$11, 1.0f, -1.0f, (float)$$9 * -0.001f).a(-1).a($$16, $$17).c($$3);
                $$18.a($$11, -1.0f, -1.0f, (float)$$9 * -0.001f).a(-1).a($$14, $$17).c($$3);
                $$0.b();
                if ($$10.g().isPresent()) {
                    fhx $$19 = fgo.Q().h;
                    wz $$20 = $$10.g().get();
                    float $$21 = $$19.a($$20);
                    float f2 = 25.0f / $$21;
                    Objects.requireNonNull($$19);
                    float $$22 = ayo.a(f2, 0.0f, 6.0f / 9.0f);
                    $$0.a();
                    $$0.a(0.0f + (float)$$10.d() / 2.0f + 64.0f - $$21 * $$22 / 2.0f, 0.0f + (float)$$10.e() / 2.0f + 64.0f + 4.0f, -0.025f);
                    $$0.b($$22, $$22, 1.0f);
                    $$0.a(0.0f, 0.0f, -0.1f);
                    $$19.a($$20, 0.0f, 0.0f, -1, false, $$0.c().a(), $$1, fhx.a.a, Integer.MIN_VALUE, $$3);
                    $$0.b();
                }
                ++$$9;
            }
        }

        @Override
        public void close() {
            this.c.close();
        }
    }
}

