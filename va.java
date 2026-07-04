/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInput;
import java.io.IOException;

public interface va<T extends uy> {
    public T c(DataInput var1, uk var2) throws IOException;

    public uv.b a(DataInput var1, uv var2, uk var3) throws IOException;

    default public void b(DataInput $$0, uv $$1, uk $$2) throws IOException {
        switch ($$1.b(this)) {
            case a: {
                this.a($$0, $$1, $$2);
                break;
            }
            case c: {
                break;
            }
            case b: {
                this.b($$0, $$2);
            }
        }
    }

    public void a(DataInput var1, int var2, uk var3) throws IOException;

    public void b(DataInput var1, uk var2) throws IOException;

    default public boolean d() {
        return false;
    }

    public String a();

    public String b();

    public static va<ud> a(final int $$0) {
        return new va<ud>(){

            private IOException c() {
                return new IOException("Invalid tag id: " + $$0);
            }

            public ud a(DataInput $$02, uk $$1) throws IOException {
                throw this.c();
            }

            @Override
            public uv.b a(DataInput $$02, uv $$1, uk $$2) throws IOException {
                throw this.c();
            }

            @Override
            public void a(DataInput $$02, int $$1, uk $$2) throws IOException {
                throw this.c();
            }

            @Override
            public void b(DataInput $$02, uk $$1) throws IOException {
                throw this.c();
            }

            @Override
            public String a() {
                return "INVALID[" + $$0 + "]";
            }

            @Override
            public String b() {
                return "UNKNOWN_" + $$0;
            }

            @Override
            public /* synthetic */ uy c(DataInput dataInput, uk uk2) throws IOException {
                return this.a(dataInput, uk2);
            }
        };
    }

    public static interface b<T extends uy>
    extends va<T> {
        @Override
        default public void a(DataInput $$0, int $$1, uk $$2) throws IOException {
            for (int $$3 = 0; $$3 < $$1; ++$$3) {
                this.b($$0, $$2);
            }
        }
    }

    public static interface a<T extends uy>
    extends va<T> {
        @Override
        default public void b(DataInput $$0, uk $$1) throws IOException {
            $$0.skipBytes(this.c());
        }

        @Override
        default public void a(DataInput $$0, int $$1, uk $$2) throws IOException {
            $$0.skipBytes(this.c() * $$1);
        }

        public int c();
    }
}

