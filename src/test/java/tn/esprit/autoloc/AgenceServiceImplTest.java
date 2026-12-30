package tn.esprit.autoloc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.MultipleResultsException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.dto.AgenceVehiculeCount;
import tn.esprit.autoloc.service.AgenceServiceImpl;
import tn.esprit.autoloc.service.IEmployeeService;
import tn.esprit.autoloc.service.IVehiculeService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AgenceServiceImplTest extends AbstractGenericServiceTest<Agence> {

    private IAgenceRepository agenceRepository;
    private IVehiculeService vehiculeService;
    private IEmployeeService employeService;
    private AgenceServiceImpl agenceService;

    @BeforeEach
    void setUp() {
        agenceRepository = mock(IAgenceRepository.class);
        vehiculeService = mock(IVehiculeService.class);
        employeService = mock(IEmployeeService.class);
        agenceService = new AgenceServiceImpl(agenceRepository, vehiculeService, employeService);
        repository = agenceRepository;
        service = agenceService;
    }

    @Override
    Agence valid() {
        Agence a = new Agence();
        a.setNom("Agence Tunis");
        a.setAdresse("Avenue Habib Bourguiba");
        return a;
    }

    @Override
    Agence withId() {
        Agence a = valid();
        a.setIdAgence(1L);
        return a;
    }

    @Override
    Agence invalid() {
        return new Agence();
    }

    @Test
    void hasVehicles() {
        Agence a = withId();
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));
        assertFalse(agenceService.hasVehicles(1L));

        a.addVehicule(new Vehicule());
        assertTrue(agenceService.hasVehicles(1L));
    }

    @Test
    void simulerShouldSumTarifs() {
        Agence a = withId();
        a.addVehicule(new Vehicule());
        a.addVehicule(new Vehicule());
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(a));
        when(vehiculeService.calculTarif(any(), eq(3), eq(VehiculeOffre.STANDARD))).thenReturn(100.0);

        String rapport = agenceService.simuler(1L, 3, VehiculeOffre.STANDARD);

        assertTrue(rapport.contains("Total tarifs : 200.0"));
    }

    @Test
    void updateAvecEmployesShouldAddEmployees() {
        Agence existing = withId();
        Agence data = valid();
        Employe e = new Employe();
        data.addEmploye(e);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(agenceRepository.save(existing)).thenReturn(existing);

        Agence result = agenceService.updateAvecEmployes(1L, data);

        assertEquals(1, result.getEffectif());
        assertSame(existing, e.getAgence());
        verify(employeService).create(e);
    }

    @Test
    void updateAvecEmployesShouldRejectInvalidData() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(withId()));
        Agence data = invalid();
        assertThrows(IllegalArgumentException.class,
                () -> agenceService.updateAvecEmployes(1L, data));
    }

    @Test
    void findByNom() {
        Agence a = valid();
        when(agenceRepository.findAllByNom("un")).thenReturn(List.of(a));
        when(agenceRepository.findAllByNom("aucun")).thenReturn(List.of());
        when(agenceRepository.findAllByNom("deux")).thenReturn(List.of(a, valid()));

        assertSame(a, agenceService.findByNom("un"));
        assertThrows(ResourceNotFoundException.class, () -> agenceService.findByNom("aucun"));
        assertThrows(MultipleResultsException.class, () -> agenceService.findByNom("deux"));
    }

    @Test
    void findByAdresseAndCounts() {
        List<Agence> agences = List.of(valid());
        List<AgenceVehiculeCount> counts = List.of();
        when(agenceRepository.findByAdresseContainingIgnoreCase("tunis")).thenReturn(agences);
        when(agenceRepository.findAgencesWithVehiculeCount()).thenReturn(counts);

        assertSame(agences, agenceService.findByAdresse("tunis"));
        assertSame(counts, agenceService.findAgencesWithVehiculeCount());
    }

    @Test
    void checkEffectifShouldHandleBothCases() {
        when(agenceRepository.findAgencesWithVehiculeCount())
                .thenReturn(List.of(new AgenceVehiculeCount(1L, "A", 2, 0L, 1L)))
                .thenReturn(List.of(new AgenceVehiculeCount(2L, "B", 1, 0L, 1L)));

        assertDoesNotThrow(() -> {
            agenceService.checkEffectif();
            agenceService.checkEffectif();
        });
        verify(agenceRepository, times(2)).findAgencesWithVehiculeCount();
    }
}