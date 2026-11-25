package tn.esprit.autoloc;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.repository.IEmployeeRepository;
import tn.esprit.autoloc.service.EmployeeServiceImpl;

import static org.mockito.Mockito.mock;

class EmployeeServiceImplTest extends AbstractGenericServiceTest<Employe> {

    @BeforeEach
    void setUp() {
        IEmployeeRepository repo = mock(IEmployeeRepository.class);
        repository = repo;
        service = new EmployeeServiceImpl(repo);
    }

    @Override
    Employe valid() {
        Employe e = new Employe();
        e.setNom("Trabelsi");
        e.setPrenom("Aya");
        return e;
    }

    @Override
    Employe withId() {
        Employe e = valid();
        e.setIdEmploye(1L);
        return e;
    }

    @Override
    Employe invalid() {
        return new Employe();
    }
}