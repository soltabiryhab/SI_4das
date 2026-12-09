package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.repository.IPaiementRepository;

@Service
public class PaiementServiceImpl extends GenericServiceImpl<Paiement, Long>
        implements IPaiementService {

    public PaiementServiceImpl(IPaiementRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Paiement entity, boolean isNew) {
        return entity != null
                && entity.getMontant() != null
                && entity.getDatePaiement() != null
                && (!isNew || entity.getIdPaiement() == null);
    }

    @Override
    public String getEntityName() {
        return "Paiement";
    }

    @Override
    public Long getId(Paiement entity) {
        return entity.getIdPaiement();
    }

    @Override
    public void setFields(Paiement source, Paiement target) {
        target.setMontant(source.getMontant());
        target.setDatePaiement(source.getDatePaiement());
        target.setModePaiement(source.getModePaiement());
        target.setContrat(source.getContrat());
    }
}