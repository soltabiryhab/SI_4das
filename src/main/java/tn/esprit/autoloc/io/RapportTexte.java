package tn.esprit.autoloc.io;

import tn.esprit.autoloc.domain.Agence;

public class RapportTexte implements Rapport {

    @Override
    public String entete(Agence a) {
        return "Agence #" + a.getIdAgence() + " | " + a.getNom() + " | Tel: " + a.getTelephone();
    }

    @Override
    public String generer(Agence a, double total) {
        return entete(a) + "\nTotal tarifs : " + total;
    }
}