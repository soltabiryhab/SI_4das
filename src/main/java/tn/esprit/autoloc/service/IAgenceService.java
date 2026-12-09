package tn.esprit.autoloc.service;

import java.util.List;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculeCount;

public interface IAgenceService extends IGenericService<Agence, Long> {

    boolean hasVehicles(Long id);

    Agence findByNom(String nom);

    List<Agence> findByAdresse(String adresse);

    List<AgenceVehiculeCount> findAgencesWithVehiculeCount();

    // chapitre 12 : contrôle de l'effectif
    void checkEffectif();
}