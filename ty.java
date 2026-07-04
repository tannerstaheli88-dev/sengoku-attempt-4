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

public class ty
extends ua<tz> {
    private static final int b = 24;
    public static final va<ty> a = new va.b<ty>(){

        public ty a(DataInput $$0, uk $$1) throws IOException {
            return new ty(1.d($$0, $$1));
        }

        @Override
        public uv.b a(DataInput $$0, uv $$1, uk $$2) throws IOException {
            return $$1.a(1.d($$0, $$2));
        }

        private static byte[] d(DataInput $$0, uk $$1) throws IOException {
            $$1.b(24L);
            int $$2 = $$0.readInt();
            $$1.a(1L, $$2);
            byte[] $$3 = new byte[$$2];
            $$0.readFully($$3);
            return $$3;
        }

        @Override
        public void b(DataInput $$0, uk $$1) throws IOException {
            $$0.skipBytes($$0.readInt() * 1);
        }

        @Override
        public String a() {
            return "BYTE[]";
        }

        @Override
        public String b() {
            return "TAG_Byte_Array";
        }

        @Override
        public /* synthetic */ uy c(DataInput dataInput, uk uk2) throws IOException {
            return this.a(dataInput, uk2);
        }
    };
    private byte[] c;

    public ty(byte[] $$0) {
        this.c = $$0;
    }

    public ty(List<Byte> $$0) {
        this(ty.a($$0));
    }

    private static byte[] a(List<Byte> $$0) {
        byte[] $$1 = new byte[$$0.size()];
        for (int $$2 = 0; $$2 < $$0.size(); ++$$2) {
            Byte $$3 = $$0.get($$2);
            $$1[$$2] = $$3 == null ? (byte)0 : $$3;
        }
        return $$1;
    }

    @Override
    public void a(DataOutput $$0) throws IOException {
        $$0.writeInt(this.c.length);
        $$0.write(this.c);
    }

    @Override
    public int a() {
        return 24 + 1 * this.c.length;
    }

    @Override
    public byte b() {
        return 7;
    }

    public va<ty> c() {
        return a;
    }

    @Override
    public String toString() {
        return this.s_();
    }

    @Override
    public uy d() {
        byte[] $$0 = new byte[this.c.length];
        System.arraycopy(this.c, 0, $$0, 0, this.c.length);
        return new ty($$0);
    }

    @Override
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        return $$0 instanceof ty && Arrays.equals(this.c, ((ty)$$0).c);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.c);
    }

    @Override
    public void a(vc $$0) {
        $$0.a(this);
    }

    public byte[] e() {
        return this.c;
    }

    @Override
    public int size() {
        return this.c.length;
    }

    public tz a(int $$0) {
        return tz.a(this.c[$$0]);
    }

    public tz a(int $$0, tz $$1) {
        byte $$2 = this.c[$$0];
        this.c[$$0] = $$1.i();
        return tz.a($$2);
    }

    public void b(int $$0, tz $$1) {
        this.c = ArrayUtils.add((byte[])this.c, (int)$$0, (byte)$$1.i());
    }

    @Override
    public boolean a(int $$0, uy $$1) {
        if ($$1 instanceof ur) {
            this.c[$$0] = ((ur)$$1).i();
            return true;
        }
        return false;
    }

    @Override
    public boolean b(int $$0, uy $$1) {
        if ($$1 instanceof ur) {
            this.c = ArrayUtils.add((byte[])this.c, (int)$$0, (byte)((ur)$$1).i());
            return true;
        }
        return false;
    }

    public tz b(int $$0) {
        byte $$1 = this.c[$$0];
        this.c = ArrayUtils.remove((byte[])this.c, (int)$$0);
        return tz.a($$1);
    }

    @Override
    public byte f() {
        return 1;
    }

    @Override
    public void clear() {
        this.c = new byte[0];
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
        this.b(n2, (tz)uy2);
    }

    @Override
    public /* synthetic */ uy d(int n2, uy uy2) {
        return this.a(n2, (tz)uy2);
    }

    @Override
    public /* synthetic */ Object remove(int n2) {
        return this.b(n2);
    }

    @Override
    public /* synthetic */ void add(int n2, Object object) {
        this.b(n2, (tz)object);
    }

    @Override
    public /* synthetic */ Object set(int n2, Object object) {
        return this.a(n2, (tz)object);
    }

    @Override
    public /* synthetic */ Object get(int n2) {
        return this.a(n2);
    }
}

