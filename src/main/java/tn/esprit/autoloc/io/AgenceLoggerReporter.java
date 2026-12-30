package tn.esprit.autoloc.io;

import java.util.logging.Logger;

public class AgenceLoggerReporter implements IAgenceReporter {

    private static final Logger LOGGER = Logger.getLogger(AgenceLoggerReporter.class.getName());

    @Override
    public void putHeader(String msg) {
        LOGGER.info(msg);
    }

    @Override
    public void putTarif(String msg) {
        LOGGER.info(msg);
    }

    @Override
    public void putEffectif(String msg) {
        LOGGER.info(msg);
    }

    @Override
    public String getString() {
        return "";
    }
}