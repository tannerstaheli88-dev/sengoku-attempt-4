/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.context.ContextChain
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.logging.LogUtils
 *  org.apache.commons.io.IOUtils
 *  org.slf4j.Logger
 */
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Collection;
import java.util.Locale;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;

public class amk {
    static final Logger a = LogUtils.getLogger();
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.debug.notRunning"));
    private static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("commands.debug.alreadyRunning"));
    static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("commands.debug.function.noRecursion"));
    static final SimpleCommandExceptionType e = new SimpleCommandExceptionType((Message)wz.c("commands.debug.function.noReturnRun"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("debug").requires($$0 -> $$0.c(3))).then(eu.a("start").executes($$0 -> amk.a((et)$$0.getSource())))).then(eu.a("stop").executes($$0 -> amk.b((et)$$0.getSource())))).then(((LiteralArgumentBuilder)eu.a("function").requires($$0 -> $$0.c(3))).then(eu.a("name", hb.a()).suggests(amy.b).executes((Command)new a()))));
    }

    private static int a(et $$0) throws CommandSyntaxException {
        MinecraftServer $$1 = $$0.l();
        if ($$1.bi()) {
            throw c.create();
        }
        $$1.bj();
        $$0.a(() -> wz.c("commands.debug.started"), true);
        return 0;
    }

    private static int b(et $$0) throws CommandSyntaxException {
        MinecraftServer $$1 = $$0.l();
        if (!$$1.bi()) {
            throw b.create();
        }
        bne $$2 = $$1.bk();
        double $$3 = (double)$$2.g() / (double)azp.a;
        double $$4 = (double)$$2.f() / $$3;
        $$0.a(() -> wz.a("commands.debug.stopped", new Object[]{String.format(Locale.ROOT, "%.2f", $$3), $$2.f(), String.format(Locale.ROOT, "%.2f", $$4)}), true);
        return (int)$$4;
    }

    static class a
    extends hp.b<et>
    implements hp.a<et> {
        a() {
        }

        @Override
        public void a(et $$0, ContextChain<et> $$1, hn $$2, ht<et> $$3) throws CommandSyntaxException {
            if ($$2.c()) {
                throw e.create();
            }
            if ($$3.a() != null) {
                throw d.create();
            }
            CommandContext $$42 = $$1.getTopContext();
            Collection<ig<et>> $$52 = hb.a((CommandContext<et>)$$42, "name");
            MinecraftServer $$6 = $$0.l();
            String $$7 = "debug-trace-" + ad.f() + ".txt";
            CommandDispatcher<et> $$8 = $$0.l().aF().a();
            int $$9 = 0;
            try {
                Path $$10 = $$6.c("debug");
                Files.createDirectories($$10, new FileAttribute[0]);
                final PrintWriter $$11 = new PrintWriter(Files.newBufferedWriter($$10.resolve($$7), StandardCharsets.UTF_8, new OpenOption[0]));
                b $$12 = new b($$11);
                $$3.a($$12);
                for (final ig<et> $$13 : $$52) {
                    try {
                        et $$14 = $$0.a($$12).b(2);
                        ii<et> $$15 = $$13.a(null, $$8);
                        $$3.a(new hz<et>(this, $$15, eq.a, false){

                            @Override
                            public void a(et $$0, hs<et> $$1, hu $$2) {
                                $$11.println($$13.a());
                                super.a($$0, $$1, $$2);
                            }

                            @Override
                            public /* synthetic */ void execute(Object object, hs hs2, hu hu2) {
                                this.a((et)object, (hs<et>)hs2, hu2);
                            }
                        }.bind($$14));
                        $$9 += $$15.b().size();
                    }
                    catch (ew $$16) {
                        $$0.b($$16.a());
                    }
                }
            }
            catch (IOException | UncheckedIOException $$17) {
                a.warn("Tracing failed", (Throwable)$$17);
                $$0.b(wz.c("commands.debug.function.traceFailed"));
            }
            int $$18 = $$9;
            $$3.a(($$4, $$5) -> {
                if ($$52.size() == 1) {
                    $$0.a(() -> wz.a("commands.debug.function.success.single", $$18, wz.a(((ig)$$52.iterator().next()).a()), $$7), true);
                } else {
                    $$0.a(() -> wz.a("commands.debug.function.success.multiple", $$18, $$52.size(), $$7), true);
                }
            });
        }

        @Override
        public /* synthetic */ void b(ev ev2, ContextChain contextChain, hn hn2, ht ht2) throws CommandSyntaxException {
            this.a((et)ev2, (ContextChain<et>)contextChain, hn2, (ht<et>)ht2);
        }
    }

    static class b
    implements es,
    hv {
        public static final int b = 1;
        private final PrintWriter c;
        private int d;
        private boolean e;

        b(PrintWriter $$0) {
            this.c = $$0;
        }

        private void a(int $$0) {
            this.b($$0);
            this.d = $$0;
        }

        private void b(int $$0) {
            for (int $$1 = 0; $$1 < $$0 + 1; ++$$1) {
                this.c.write("    ");
            }
        }

        private void e() {
            if (this.e) {
                this.c.println();
                this.e = false;
            }
        }

        @Override
        public void a(int $$0, String $$1) {
            this.e();
            this.a($$0);
            this.c.print("[C] ");
            this.c.print($$1);
            this.e = true;
        }

        @Override
        public void a(int $$0, String $$1, int $$2) {
            if (this.e) {
                this.c.print(" -> ");
                this.c.println($$2);
                this.e = false;
            } else {
                this.a($$0);
                this.c.print("[R = ");
                this.c.print($$2);
                this.c.print("] ");
                this.c.println($$1);
            }
        }

        @Override
        public void a(int $$0, akr $$1, int $$2) {
            this.e();
            this.a($$0);
            this.c.print("[F] ");
            this.c.print($$1);
            this.c.print(" size=");
            this.c.println($$2);
        }

        @Override
        public void a(String $$0) {
            this.e();
            this.a(this.d + 1);
            this.c.print("[E] ");
            this.c.print($$0);
        }

        @Override
        public void a(wz $$0) {
            this.e();
            this.b(this.d + 1);
            this.c.print("[M] ");
            this.c.println($$0.getString());
        }

        @Override
        public boolean k_() {
            return true;
        }

        @Override
        public boolean w_() {
            return true;
        }

        @Override
        public boolean M_() {
            return false;
        }

        @Override
        public boolean l_() {
            return true;
        }

        @Override
        public void close() {
            IOUtils.closeQuietly((Writer)this.c);
        }
    }
}

