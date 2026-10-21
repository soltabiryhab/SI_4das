package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.utils.Utils;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long> implements IVehiculeService {

    public VehiculeServiceImpl(IVehiculeRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Vehicule v, boolean isNew) {
        if (v == null) return false;
        if (!Utils.isNotEmpty(v.getMarque())) return false;
        if (isNew && v.getIdVehicule() != null) return false;
        return true;
    }

    @Override
    public String getEntityName() { return "Vehicule"; }

    @Override
    public Long getId(Vehicule entity) { return entity.getIdVehicule(); }

    @Override
    public void setFields(Vehicule source, Vehicule target) {
        target.setMarque(source.getMarque());
        target.setModele(source.getModele());
        target.setImmatriculation(source.getImmatriculation());
        target.setCategorie(source.getCategorie());
        target.setStatut(source.getStatut());
    }
}