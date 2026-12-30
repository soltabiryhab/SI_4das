package tn.esprit.autoloc;

import org.junit.jupiter.api.BeforeEach;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.repository.IPaiementRepository;
import tn.esprit.autoloc.service.PaiementServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.Mockito.mock;

class PaiementServiceImplTest extends AbstractGenericServiceTest<Paiement> {

    @BeforeEach
    void setUp() {
        IPaiementRepository repo = mock(IPaiementRepository.class);
        repository = repo;
        service = new PaiementServiceImpl(repo);
    }

    @Override
    Paiement valid() {
        Paiement p = new Paiement();
        p.setMontant(new BigDecimal("100.00"));
        p.setDatePaiement(LocalDate.of(2026, 12, 1));
        return p;
    }

    @Override
    Paiement withId() {
        Paiement p = valid();
        p.setIdPaiement(1L);
        return p;
    }

    @Override
    Paiement invalid() {
        return new Paiement();
    }
}