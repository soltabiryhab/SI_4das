package tn.esprit.autoloc.io;

import lombok.extern.slf4j.Slf4j;
import tn.esprit.autoloc.domain.Agence;

@Slf4j
public class ConsoleRapportDecorator implements Rapport {

    private final Rapport delegate;

    public ConsoleRapportDecorator(Rapport delegate) {
        this.delegate = delegate;
    }

    @Override
    public String entete(Agence a) {
        return delegate.entete(a);
    }

    @Override
    public String generer(Agence a, double total) {
        log.info(delegate.entete(a));
        return delegate.generer(a, total);
    }
}