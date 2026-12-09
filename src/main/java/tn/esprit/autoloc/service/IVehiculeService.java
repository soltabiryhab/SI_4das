package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.List;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {

    double calculTarif(Vehicule v, int jours, VehiculeOffre offre);

    void desaffecter(Long id);

    void affecterAgence(Long vehiculeId, Long agenceId);

    void affecterEquipement(Long vehiculeId, Long equipementId);

    // ---------- Chapitre 11 ----------
    List<Vehicule> findByTarifMin(BigDecimal tarif);

    Vehicule findByImmatriculation(String immatriculation);

    List<Vehicule> findByAgenceEffectifMin(int effectif);

    List<String> findMarques();

    List<Vehicule> findTarifSuperieurMoyenne();

    Vehicule createDefault();
}