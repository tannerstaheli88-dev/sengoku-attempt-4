package com.shioh.sengoku.util;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.LoggerConfig;
import org.apache.logging.log4j.core.filter.AbstractFilter;

/**
 * Suppresses vanilla's "Detected setBlock in a far chunk" log spam.
 *
 * That message comes from WorldGenRegion.ensureCanWrite() and is purely diagnostic —
 * it does NOT cancel or drop the setBlock call, the block is still placed either way.
 * It only fires because our terrain/water-support fill (TerrainFillingWithWaterProjection)
 * intentionally writes slightly outside the chunk currently being decorated to build
 * natural slopes/support pillars. That's expected and harmless, so we just silence the
 * log line itself rather than changing the fill logic (which works correctly as-is).
 *
 * Call FarChunkLogSuppressor.install() once, as early as possible during mod init.
 */
public final class FarChunkLogSuppressor {

    private static volatile boolean installed = false;

    private FarChunkLogSuppressor() {}

    public static synchronized void install() {
        if (installed) {
            return;
        }
        installed = true;

        LoggerContext ctx = (LoggerContext) LogManager.getContext(false);
        Configuration config = ctx.getConfiguration();
        LoggerConfig rootConfig = config.getRootLogger();
        rootConfig.addFilter(new FarChunkFilter());
        ctx.updateLoggers();
    }

    private static final class FarChunkFilter extends AbstractFilter {
        private static final String NEEDLE = "Detected setBlock in a far chunk";

        @Override
        public Result filter(LogEvent event) {
            return matches(event) ? Result.DENY : Result.NEUTRAL;
        }

        private boolean matches(LogEvent event) {
            if (event == null || event.getMessage() == null) {
                return false;
            }
            String formatted = event.getMessage().getFormattedMessage();
            return formatted != null && formatted.startsWith(NEEDLE);
        }
    }
}