/*
 * Decompiled with CFR 0.152.
 */
public class aeu
implements zg<abu> {
    public static final yx<vw, aeu> a = zg.a(aeu::a, aeu::new);
    private final int b;

    public aeu(int $$0) {
        this.b = $$0;
    }

    private aeu(vw $$0) {
        this.b = $$0.readByte();
    }

    @Override
    private void a(vw $$0) {
        $$0.k(this.b);
    }

    @Override
    public zi<aeu> a() {
        return agg.ax;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    public int b() {
        return this.b;
    }
}

