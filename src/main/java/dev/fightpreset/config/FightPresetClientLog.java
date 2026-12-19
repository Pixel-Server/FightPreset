package dev.fightpreset.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FightPresetClientLog {
    private static final Logger LOGGER = LoggerFactory.getLogger("FightPreset");
    private FightPresetClientLog() {}
    public static void error(String message, Throwable error) { LOGGER.error(message, error); }
}
