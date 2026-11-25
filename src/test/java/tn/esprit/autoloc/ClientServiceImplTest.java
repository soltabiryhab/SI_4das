package tn.esprit.autoloc;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.service.ClientServiceImpl;

import static org.mockito.Mockito.mock;

class ClientServiceImplTest extends AbstractGenericServiceTest<Client> {

    @BeforeEach
    void setUp() {
        IClientRepository repo = mock(IClientRepository.class);
        repository = repo;
        service = new ClientServiceImpl(repo);
    }

    @Override
    Client valid() {
        Client c = new Client();
        c.setNom("Ben Ali");
        c.setPrenom("Sami");
        return c;
    }

    @Override
    Client withId() {
        Client c = valid();
        c.setIdClient(1L);
        return c;
    }

    @Override
    Client invalid() {
        return new Client();
    }
}