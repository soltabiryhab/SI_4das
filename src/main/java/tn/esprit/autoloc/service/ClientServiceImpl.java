package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.utils.Utils;

@Service
public class ClientServiceImpl extends GenericServiceImpl<Client, Long> implements IClientService {

    public ClientServiceImpl(IClientRepository repository) {
        super(repository);
    }

    @Override
    public boolean check(Client c, boolean isNew) {
        if (c == null) return false;
        if (!Utils.isNotEmpty(c.getNom())) return false;
        if (isNew && c.getIdClient() != null) return false;
        return true;
    }

    @Override
    public String getEntityName() {
        return "Client";
    }

    @Override
    public Long getId(Client entity) {
        return entity.getIdClient();
    }

    @Override
    public void setFields(Client source, Client target) {
        target.setNom(source.getNom());
        target.setPrenom(source.getPrenom());
        target.setEmail(source.getEmail());
        target.setTelephone(source.getTelephone());
    }
}