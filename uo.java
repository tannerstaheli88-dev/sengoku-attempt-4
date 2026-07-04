/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.io.BufferedOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UTFDataFormatException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.annotation.Nullable;

public class uo {
    private static final OpenOption[] a = new OpenOption[]{StandardOpenOption.SYNC, StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};

    public static ub a(Path $$0, uk $$1) throws IOException {
        try (InputStream $$2 = Files.newInputStream($$0, new OpenOption[0]);){
            ub ub2;
            try (axx $$3 = new axx($$2);){
                ub2 = uo.a($$3, $$1);
            }
            return ub2;
        }
    }

    private static DataInputStream a(InputStream $$0) throws IOException {
        return new DataInputStream(new axx(new GZIPInputStream($$0)));
    }

    private static DataOutputStream a(OutputStream $$0) throws IOException {
        return new DataOutputStream(new BufferedOutputStream(new GZIPOutputStream($$0)));
    }

    public static ub a(InputStream $$0, uk $$1) throws IOException {
        try (DataInputStream $$2 = uo.a($$0);){
            ub ub2 = uo.a($$2, $$1);
            return ub2;
        }
    }

    public static void a(Path $$0, uv $$1, uk $$2) throws IOException {
        try (InputStream $$3 = Files.newInputStream($$0, new OpenOption[0]);
             axx $$4 = new axx($$3);){
            uo.a($$4, $$1, $$2);
        }
    }

    public static void a(InputStream $$0, uv $$1, uk $$2) throws IOException {
        try (DataInputStream $$3 = uo.a($$0);){
            uo.a((DataInput)$$3, $$1, $$2);
        }
    }

    public static void a(ub $$0, Path $$1) throws IOException {
        try (OutputStream $$2 = Files.newOutputStream($$1, a);
             BufferedOutputStream $$3 = new BufferedOutputStream($$2);){
            uo.a($$0, $$3);
        }
    }

    public static void a(ub $$0, OutputStream $$1) throws IOException {
        try (DataOutputStream $$2 = uo.a($$1);){
            uo.a($$0, (DataOutput)$$2);
        }
    }

    public static void b(ub $$0, Path $$1) throws IOException {
        try (OutputStream $$2 = Files.newOutputStream($$1, a);
             BufferedOutputStream $$3 = new BufferedOutputStream($$2);
             DataOutputStream $$4 = new DataOutputStream($$3);){
            uo.a($$0, (DataOutput)$$4);
        }
    }

    @Nullable
    public static ub a(Path $$0) throws IOException {
        if (!Files.exists($$0, new LinkOption[0])) {
            return null;
        }
        try (InputStream $$1 = Files.newInputStream($$0, new OpenOption[0]);){
            ub ub2;
            try (DataInputStream $$2 = new DataInputStream($$1);){
                ub2 = uo.a($$2, uk.a());
            }
            return ub2;
        }
    }

    public static ub a(DataInput $$0) throws IOException {
        return uo.a($$0, uk.a());
    }

    public static ub a(DataInput $$0, uk $$1) throws IOException {
        uy $$2 = uo.c($$0, $$1);
        if ($$2 instanceof ub) {
            return (ub)$$2;
        }
        throw new IOException("Root tag must be a named compound tag");
    }

    public static void a(ub $$0, DataOutput $$1) throws IOException {
        uo.c($$0, $$1);
    }

    public static void a(DataInput $$0, uv $$1, uk $$2) throws IOException {
        va<?> $$3 = vb.a($$0.readByte());
        if ($$3 == ud.a) {
            if ($$1.b(ud.a) == uv.b.a) {
                $$1.a();
            }
            return;
        }
        switch ($$1.b($$3)) {
            case c: {
                break;
            }
            case b: {
                uw.a($$0);
                $$3.b($$0, $$2);
                break;
            }
            case a: {
                uw.a($$0);
                $$3.a($$0, $$1, $$2);
            }
        }
    }

    public static uy b(DataInput $$0, uk $$1) throws IOException {
        byte $$2 = $$0.readByte();
        if ($$2 == 0) {
            return ud.b;
        }
        return uo.a($$0, $$1, $$2);
    }

    public static void a(uy $$0, DataOutput $$1) throws IOException {
        $$1.writeByte($$0.b());
        if ($$0.b() == 0) {
            return;
        }
        $$0.a($$1);
    }

    public static void b(uy $$0, DataOutput $$1) throws IOException {
        $$1.writeByte($$0.b());
        if ($$0.b() == 0) {
            return;
        }
        $$1.writeUTF("");
        $$0.a($$1);
    }

    public static void c(uy $$0, DataOutput $$1) throws IOException {
        uo.b($$0, new a($$1));
    }

    private static uy c(DataInput $$0, uk $$1) throws IOException {
        byte $$2 = $$0.readByte();
        if ($$2 == 0) {
            return ud.b;
        }
        uw.a($$0);
        return uo.a($$0, $$1, $$2);
    }

    private static uy a(DataInput $$0, uk $$1, byte $$2) {
        try {
            return vb.a($$2).c($$0, $$1);
        }
        catch (IOException $$3) {
            o $$4 = o.a($$3, "Loading NBT data");
            p $$5 = $$4.a("NBT Tag");
            $$5.a("Tag type", $$2);
            throw new us($$4);
        }
    }

    public static class a
    extends axr {
        public a(DataOutput $$0) {
            super($$0);
        }

        @Override
        public void writeUTF(String $$0) throws IOException {
            try {
                super.writeUTF($$0);
            }
            catch (UTFDataFormatException $$1) {
                ad.a("Failed to write NBT String", (Throwable)$$1);
                super.writeUTF("");
            }
        }
    }
}

