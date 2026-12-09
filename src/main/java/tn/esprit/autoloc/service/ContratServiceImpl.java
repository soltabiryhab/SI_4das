package tn.esprit.autoloc.service;

import java.util.List;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.IContratRepository;

@Service
public class ContratServiceImpl extends GenericServiceImpl<Contrat, Long> implements IContratService {

    private final IContratRepository contratRepository;

    public ContratServiceImpl(IContratRepository repository) {
        super(repository);
        this.contratRepository = repository;
    }

    @Override
    public boolean check(Contrat c, boolean isNew) {
        if (c == null) return false;
        if (c.getDateSignature() == null) return false;
        if (c.getMontantTotal() == null) return false;
        return !(isNew && c.getIdContrat() != null);
    }

    @Override
    public String getEntityName() {
        return "Contrat";
    }

    @Override
    public Long getId(Contrat entity) {
        return entity.getIdContrat();
    }

    @Override
    public void setFields(Contrat source, Contrat target) {
        target.setDateSignature(source.getDateSignature());
        target.setMontantTotal(source.getMontantTotal());
    }

    @Override
    public List<Contrat> findSignedThisYear() {
        return contratRepository.findSignedThisYear();
    }
}