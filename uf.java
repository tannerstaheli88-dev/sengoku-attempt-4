/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 */
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.lang3.ArrayUtils;

public class uf
extends ua<ug> {
    private static final int b = 24;
    public static final va<uf> a = new va.b<uf>(){

        public uf a(DataInput $$0, uk $$1) throws IOException {
            return new uf(1.d($$0, $$1));
        }

        @Override
        public uv.b a(DataInput $$0, uv $$1, uk $$2) throws IOException {
            return $$1.a(1.d($$0, $$2));
        }

        private static int[] d(DataInput $$0, uk $$1) throws IOException {
            $$1.b(24L);
            int $$2 = $$0.readInt();
            $$1.a(4L, $$2);
            int[] $$3 = new int[$$2];
            for (int $$4 = 0; $$4 < $$2; ++$$4) {
                $$3[$$4] = $$0.readInt();
            }
            return $$3;
        }

        @Override
        public void b(DataInput $$0, uk $$1) throws IOException {
            $$0.skipBytes($$0.readInt() * 4);
        }

        @Override
        public String a() {
            return "INT[]";
        }

        @Override
        public String b() {
            return "TAG_Int_Array";
        }

        @Override
        public /* synthetic */ uy c(DataInput dataInput, uk uk2) throws IOException {
            return this.a(dataInput, uk2);
        }
    };
    private int[] c;

    public uf(int[] $$0) {
        this.c = $$0;
    }

    public uf(List<Integer> $$0) {
        this(uf.a($$0));
    }

    private static int[] a(List<Integer> $$0) {
        int[] $$1 = new int[$$0.size()];
        for (int $$2 = 0; $$2 < $$0.size(); ++$$2) {
            Integer $$3 = $$0.get($$2);
            $$1[$$2] = $$3 == null ? 0 : $$3;
        }
        return $$1;
    }

    @Override
    public void a(DataOutput $$0) throws IOException {
        $$0.writeInt(this.c.length);
        for (int $$1 : this.c) {
            $$0.writeInt($$1);
        }
    }

    @Override
    public int a() {
        return 24 + 4 * this.c.length;
    }

    @Override
    public byte b() {
        return 11;
    }

    public va<uf> c() {
        return a;
    }

    @Override
    public String toString() {
        return this.s_();
    }

    public uf e() {
        int[] $$0 = new int[this.c.length];
        System.arraycopy(this.c, 0, $$0, 0, this.c.length);
        return new uf($$0);
    }

    @Override
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        return $$0 instanceof uf && Arrays.equals(this.c, ((uf)$$0).c);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.c);
    }

    public int[] g() {
        return this.c;
    }

    @Override
    public void a(vc $$0) {
        $$0.a(this);
    }

    @Override
    public int size() {
        return this.c.length;
    }

    public ug a(int $$0) {
        return ug.a(this.c[$$0]);
    }

    public ug a(int $$0, ug $$1) {
        int $$2 = this.c[$$0];
        this.c[$$0] = $$1.g();
        return ug.a($$2);
    }

    public void b(int $$0, ug $$1) {
        this.c = ArrayUtils.add((int[])this.c, (int)$$0, (int)$$1.g());
    }

    @Override
    public boolean a(int $$0, uy $$1) {
        if ($$1 instanceof ur) {
            this.c[$$0] = ((ur)$$1).g();
            return true;
        }
        return false;
    }

    @Override
    public boolean b(int $$0, uy $$1) {
        if ($$1 instanceof ur) {
            this.c = ArrayUtils.add((int[])this.c, (int)$$0, (int)((ur)$$1).g());
            return true;
        }
        return false;
    }

    public ug b(int $$0) {
        int $$1 = this.c[$$0];
        this.c = ArrayUtils.remove((int[])this.c, (int)$$0);
        return ug.a($$1);
    }

    @Override
    public byte f() {
        return 3;
    }

    @Override
    public void clear() {
        this.c = new int[0];
    }

    @Override
    public uv.b a(uv $$0) {
        return $$0.a(this.c);
    }

    @Override
    public /* synthetic */ uy c(int n2) {
        return this.b(n2);
    }

    @Override
    public /* synthetic */ void c(int n2, uy uy2) {
        this.b(n2, (ug)uy2);
    }

    @Override
    public /* synthetic */ uy d(int n2, uy uy2) {
        return this.a(n2, (ug)uy2);
    }

    @Override
    public /* synthetic */ uy d() {
        return this.e();
    }

    @Override
    public /* synthetic */ Object remove(int n2) {
        return this.b(n2);
    }

    @Override
    public /* synthetic */ void add(int n2, Object object) {
        this.b(n2, (ug)object);
    }

    @Override
    public /* synthetic */ Object set(int n2, Object object) {
        return this.a(n2, (ug)object);
    }

    @Override
    public /* synthetic */ Object get(int n2) {
        return this.a(n2);
    }
}

