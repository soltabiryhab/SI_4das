package tn.esprit.autoloc;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.service.ContratServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.Mockito.mock;

class ContratServiceImplTest extends AbstractGenericServiceTest<Contrat> {

    @BeforeEach
    void setUp() {
        IContratRepository repo = mock(IContratRepository.class);
        repository = repo;
        service = new ContratServiceImpl(repo);
    }

    @Override
    Contrat valid() {
        Contrat c = new Contrat();
        c.setDateSignature(LocalDate.of(2026, 11, 1));
        c.setMontantTotal(new BigDecimal("500.00"));
        return c;
    }

    @Override
    Contrat withId() {
        Contrat c = valid();
        c.setIdContrat(1L);
        return c;
    }

    @Override
    Contrat invalid() {
        return new Contrat();
    }
}