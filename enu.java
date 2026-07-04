/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.Maps
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.logging.LogUtils
 *  org.apache.commons.io.IOUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;

public class enu {
    private static final Logger b = LogUtils.getLogger();
    public static final String a = "structure";
    private static final String c = "structures";
    private static final String d = ".nbt";
    private static final String e = ".snbt";
    private final Map<akr, Optional<ent>> f = Maps.newConcurrentMap();
    private final DataFixer g;
    private aue h;
    private final Path i;
    private final List<b> j;
    private final jn<dfy> k;
    private static final akk l = new akk("structure", ".nbt");

    public enu(aue $$0, erf.c $$1, DataFixer $$2, jn<dfy> $$3) {
        this.h = $$0;
        this.g = $$2;
        this.i = $$1.a(erd.i).normalize();
        this.k = $$3;
        ImmutableList.Builder $$4 = ImmutableList.builder();
        $$4.add((Object)new b(this::h, this::d));
        if (ab.aV) {
            $$4.add((Object)new b(this::g, this::c));
        }
        $$4.add((Object)new b(this::f, this::b));
        this.j = $$4.build();
    }

    public ent a(akr $$0) {
        Optional<ent> $$1 = this.b($$0);
        if ($$1.isPresent()) {
            return $$1.get();
        }
        ent $$2 = new ent();
        this.f.put($$0, Optional.of($$2));
        return $$2;
    }

    public Optional<ent> b(akr $$0) {
        return this.f.computeIfAbsent($$0, this::e);
    }

    public Stream<akr> a() {
        return this.j.stream().flatMap($$0 -> $$0.b().get()).distinct();
    }

    private Optional<ent> e(akr $$0) {
        for (b $$1 : this.j) {
            try {
                Optional<ent> $$2 = $$1.a().apply($$0);
                if (!$$2.isPresent()) continue;
                return $$2;
            }
            catch (Exception exception) {
            }
        }
        return Optional.empty();
    }

    public void a(aue $$0) {
        this.h = $$0;
        this.f.clear();
    }

    private Optional<ent> f(akr $$0) {
        akr $$12 = l.a($$0);
        return this.a(() -> this.h.open($$12), (Throwable $$1) -> b.error("Couldn't load structure {}", (Object)$$0, $$1));
    }

    private Stream<akr> b() {
        return l.a(this.h).keySet().stream().map(l::b);
    }

    private Optional<ent> g(akr $$0) {
        return this.a($$0, Paths.get(tn.c, new String[0]));
    }

    private Stream<akr> c() {
        Path $$0 = Paths.get(tn.c, new String[0]);
        if (!Files.isDirectory($$0, new LinkOption[0])) {
            return Stream.empty();
        }
        ArrayList $$1 = new ArrayList();
        this.a($$0, "minecraft", e, $$1::add);
        return $$1.stream();
    }

    private Optional<ent> h(akr $$0) {
        if (!Files.isDirectory(this.i, new LinkOption[0])) {
            return Optional.empty();
        }
        Path $$12 = this.a($$0, d);
        return this.a(() -> new FileInputStream($$12.toFile()), (Throwable $$1) -> b.error("Couldn't load structure from {}", (Object)$$12, $$1));
    }

    private Stream<akr> d() {
        if (!Files.isDirectory(this.i, new LinkOption[0])) {
            return Stream.empty();
        }
        try {
            ArrayList $$02 = new ArrayList();
            try (DirectoryStream<Path> $$1 = Files.newDirectoryStream(this.i, $$0 -> Files.isDirectory($$0, new LinkOption[0]));){
                for (Path $$2 : $$1) {
                    String $$3 = $$2.getFileName().toString();
                    Path $$4 = $$2.resolve(c);
                    this.a($$4, $$3, d, $$02::add);
                }
            }
            return $$02.stream();
        }
        catch (IOException $$5) {
            return Stream.empty();
        }
    }

    private void a(Path $$0, String $$12, String $$22, Consumer<akr> $$3) {
        int $$42 = $$22.length();
        Function<String, String> $$5 = $$1 -> $$1.substring(0, $$1.length() - $$42);
        try (Stream<Path> $$6 = Files.find($$0, Integer.MAX_VALUE, ($$1, $$2) -> $$2.isRegularFile() && $$1.toString().endsWith($$22), new FileVisitOption[0]);){
            $$6.forEach($$4 -> {
                try {
                    $$3.accept(akr.a($$12, (String)$$5.apply(this.a($$0, (Path)$$4))));
                }
                catch (aa $$5) {
                    b.error("Invalid location while listing folder {} contents", (Object)$$0, (Object)$$5);
                }
            });
        }
        catch (IOException $$7) {
            b.error("Failed to list folder {} contents", (Object)$$0, (Object)$$7);
        }
    }

    private String a(Path $$0, Path $$1) {
        return $$0.relativize($$1).toString().replace(File.separator, "/");
    }

    private Optional<ent> a(akr $$0, Path $$1) {
        Optional<ent> optional;
        block10: {
            if (!Files.isDirectory($$1, new LinkOption[0])) {
                return Optional.empty();
            }
            Path $$2 = v.b($$1, $$0.a(), e);
            BufferedReader $$3 = Files.newBufferedReader($$2);
            try {
                String $$4 = IOUtils.toString((Reader)$$3);
                optional = Optional.of(this.a(uq.a($$4)));
                if ($$3 == null) break block10;
            }
            catch (Throwable throwable) {
                try {
                    if ($$3 != null) {
                        try {
                            $$3.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                catch (NoSuchFileException $$5) {
                    return Optional.empty();
                }
                catch (CommandSyntaxException | IOException $$6) {
                    b.error("Couldn't load structure from {}", (Object)$$2, (Object)$$6);
                    return Optional.empty();
                }
            }
            $$3.close();
        }
        return optional;
    }

    /*
     * Enabled aggressive exception aggregation
     */
    private Optional<ent> a(a $$0, Consumer<Throwable> $$1) {
        try (InputStream $$2 = $$0.open();){
            Optional<ent> optional;
            try (axx $$3 = new axx($$2);){
                optional = Optional.of(this.a($$3));
            }
            return optional;
        }
        catch (FileNotFoundException $$4) {
            return Optional.empty();
        }
        catch (Throwable $$5) {
            $$1.accept($$5);
            return Optional.empty();
        }
    }

    private ent a(InputStream $$0) throws IOException {
        ub $$1 = uo.a($$0, uk.a());
        return this.a($$1);
    }

    public ent a(ub $$0) {
        ent $$1 = new ent();
        int $$2 = uq.b($$0, 500);
        $$1.a(this.k, azw.f.a(this.g, $$0, $$2));
        return $$1;
    }

    public boolean c(akr $$0) {
        Optional<ent> $$1 = this.f.get($$0);
        if ($$1.isEmpty()) {
            return false;
        }
        ent $$2 = $$1.get();
        Path $$3 = this.a($$0, d);
        Path $$4 = $$3.getParent();
        if ($$4 == null) {
            return false;
        }
        try {
            Files.createDirectories(Files.exists($$4, new LinkOption[0]) ? $$4.toRealPath(new LinkOption[0]) : $$4, new FileAttribute[0]);
        }
        catch (IOException $$5) {
            b.error("Failed to create parent directory: {}", (Object)$$4);
            return false;
        }
        ub $$6 = $$2.a(new ub());
        try (FileOutputStream $$7 = new FileOutputStream($$3.toFile());){
            uo.a($$6, $$7);
        }
        catch (Throwable $$8) {
            return false;
        }
        return true;
    }

    public Path a(akr $$0, String $$1) {
        if ($$0.a().contains("//")) {
            throw new aa("Invalid resource path: " + String.valueOf($$0));
        }
        try {
            Path $$2 = this.i.resolve($$0.b());
            Path $$3 = $$2.resolve(c);
            Path $$4 = v.b($$3, $$0.a(), $$1);
            if (!($$4.startsWith(this.i) && v.a($$4) && v.b($$4))) {
                throw new aa("Invalid resource path: " + String.valueOf($$4));
            }
            return $$4;
        }
        catch (InvalidPathException $$5) {
            throw new aa("Invalid resource path: " + String.valueOf($$0), $$5);
        }
    }

    public void d(akr $$0) {
        this.f.remove($$0);
    }

    record b(Function<akr, Optional<ent>> a, Supplier<Stream<akr>> b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "loader;lister", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "loader;lister", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "loader;lister", "a", "b"}, this, $$0);
        }
    }

    @FunctionalInterface
    static interface a {
        public InputStream open() throws IOException;
    }
}

