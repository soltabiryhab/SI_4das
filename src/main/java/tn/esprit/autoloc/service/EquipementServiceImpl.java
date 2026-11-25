package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.utils.Utils;

@Service
public class EquipementServiceImpl extends GenericServiceImpl<Equipement, Long> implements IEquipementService {

    public EquipementServiceImpl(IEquipementRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Equipement e, boolean isNew) {
        if (e == null) return false;
        if (!Utils.isNotEmpty(e.getNom())) return false;
        return !(isNew && e.getIdEquipement() != null);
    }

    @Override
    public String getEntityName() {
        return "Equipement";
    }

    @Override
    public Long getId(Equipement e) {
        return e.getIdEquipement();
    }

    @Override
    public void setFields(Equipement source, Equipement target) {
        target.setNom(source.getNom());
        target.setDescription(source.getDescription());
    }
}