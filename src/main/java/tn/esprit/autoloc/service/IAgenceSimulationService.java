package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;

public interface IAgenceSimulationService {

    String simuler(Long id, int jours, VehiculeOffre offre);
}