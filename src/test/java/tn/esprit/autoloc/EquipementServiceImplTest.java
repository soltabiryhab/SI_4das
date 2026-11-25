package tn.esprit.autoloc;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.service.EquipementServiceImpl;

import static org.mockito.Mockito.mock;

class EquipementServiceImplTest extends AbstractGenericServiceTest<Equipement> {

    @BeforeEach
    void setUp() {
        IEquipementRepository repo = mock(IEquipementRepository.class);
        repository = repo;
        service = new EquipementServiceImpl(repo);
    }

    @Override
    Equipement valid() {
        Equipement e = new Equipement();
        e.setNom("GPS");
        return e;
    }

    @Override
    Equipement withId() {
        Equipement e = valid();
        e.setIdEquipement(1L);
        return e;
    }

    @Override
    Equipement invalid() {
        return new Equipement();
    }
}