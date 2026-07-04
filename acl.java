/*
 * Decompiled with CFR 0.152.
 */
public class acl
implements zg<abu> {
    public static final yx<vw, acl> a = zg.a(acl::a, acl::new);
    private final boolean b;

    public acl(boolean $$0) {
        this.b = $$0;
    }

    private acl(vw $$0) {
        this.b = $$0.readBoolean();
    }

    @Override
    private void a(vw $$0) {
        $$0.a(this.b);
    }

    @Override
    public zi<acl> a() {
        return agg.q;
    }

    @Override
    public void a(abu $$0) {
        $$0.a(this);
    }

    public boolean b() {
        return this.b;
    }
}

