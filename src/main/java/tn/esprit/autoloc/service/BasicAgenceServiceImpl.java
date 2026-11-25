package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.utils.Utils;

@Service
public class BasicAgenceServiceImpl extends GenericServiceImpl<Agence, Long> implements IAgenceService {

    private static final String ENTITY_NAME = "Agence";

    public BasicAgenceServiceImpl(IAgenceRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Agence agence, boolean isNew) {
        if (agence == null) return false;
        if (!Utils.isNotEmpty(agence.getNom())) return false;
        if (!Utils.isNotEmpty(agence.getAdresse())) return false;
        return !(isNew && agence.getIdAgence() != null);
    }

    @Override
    public String getEntityName() {
        return ENTITY_NAME;
    }

    @Override
    public Long getId(Agence entity) {
        return entity.getIdAgence();
    }

    @Override
    public void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setAdresse(source.getAdresse());
        target.setVille(source.getVille());
        target.setTelephone(source.getTelephone());
    }

    @Override
    public boolean hasVehicles(Long id) {
        Agence agence = findById(id);
        return agence.getVehicules() != null && !agence.getVehicules().isEmpty();
    }
}