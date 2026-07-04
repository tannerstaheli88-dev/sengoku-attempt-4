/*
 * Decompiled with CFR 0.152.
 */
public class aad
implements zg<zz> {
    public static final yx<vw, aad> a = zg.a(aad::a, aad::new);
    private final int b;

    public aad(int $$0) {
        this.b = $$0;
    }

    private aad(vw $$0) {
        this.b = $$0.readInt();
    }

    @Override
    private void a(vw $$0) {
        $$0.p(this.b);
    }

    @Override
    public zi<aad> a() {
        return zy.o;
    }

    @Override
    public void a(zz $$0) {
        $$0.a(this);
    }

    public int b() {
        return this.b;
    }
}

