package tn.esprit.autoloc.io;

import java.util.logging.Logger;

public class AgenceHybridReporter implements IAgenceReporter {

    private final StringBuilder builder = new StringBuilder();
    private static final Logger LOGGER = Logger.getLogger(AgenceHybridReporter.class.getName());

    @Override
    public void putHeader(String header) {
        LOGGER.info(header);
    }

    @Override
    public void putTarif(String msg) {
        builder.append(msg);
    }

    @Override
    public void putEffectif(String msg) {
        builder.append(msg);
    }

    @Override
    public String getString() {
        return builder.toString();
    }
}