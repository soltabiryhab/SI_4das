package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.IEmployeeRepository;
import tn.esprit.autoloc.utils.Utils;

@Service
public class EmployeeServiceImpl extends GenericServiceImpl<Employe, Long> implements IEmployeeService {

    public EmployeeServiceImpl(IEmployeeRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Employe e, boolean isNew) {
        if (e == null) return false;
        if (!Utils.isNotEmpty(e.getNom())) return false;
        if (!Utils.isNotEmpty(e.getPrenom())) return false;
        if (isNew && e.getIdEmploye() != null) return false;
        return true;
    }

    @Override
    public String getEntityName() {
        return "Employe";
    }

    @Override
    public Long getId(Employe entity) {
        return entity.getIdEmploye();
    }

    @Override
    public void setFields(Employe source, Employe target) {
        target.setNom(source.getNom());
        target.setPrenom(source.getPrenom());
        target.setPoste(source.getPoste());
        target.setEmail(source.getEmail());
        target.setAgence(source.getAgence());
    }
}