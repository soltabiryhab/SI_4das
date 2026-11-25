package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;

public interface IAgenceEmployeService {

    Agence updateAvecEmployes(Long id, Agence data);
}