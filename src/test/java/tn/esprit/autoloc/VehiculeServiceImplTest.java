package tn.esprit.autoloc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.calcul.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.service.VehiculeServiceImpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class VehiculeServiceImplTest extends AbstractGenericServiceTest<Vehicule> {

    private IVehiculeRepository vehiculeRepository;
    private IAgenceRepository agenceRepository;
    private IEquipementRepository equipementRepository;
    private VehiculeServiceImpl vehiculeService;

    @BeforeEach
    void setUp() {
        vehiculeRepository = mock(IVehiculeRepository.class);
        agenceRepository = mock(IAgenceRepository.class);
        equipementRepository = mock(IEquipementRepository.class);
        vehiculeService = new VehiculeServiceImpl(
                vehiculeRepository, agenceRepository, equipementRepository,
                Map.of("standard", new StandardStrategy(),
                        "weekend", new WeekendStrategy(),
                        "longueDuree", new LongueDureeStrategy()));
        repository = vehiculeRepository;
        service = vehiculeService;
    }

    @Override
    Vehicule valid() {
        Vehicule v = new Vehicule();
        v.setMarque("Peugeot");
        v.setTarifJournalier(new BigDecimal("100"));
        return v;
    }

    @Override
    Vehicule withId() {
        Vehicule v = valid();
        v.setIdVehicule(1L);
        return v;
    }

    @Override
    Vehicule invalid() {
        return new Vehicule();
    }

    @Test
    void calculTarifShouldApplyEachStrategy() {
        Vehicule v = valid();
        assertEquals(300.0, vehiculeService.calculTarif(v, 3, VehiculeOffre.STANDARD), 0.001);
        assertEquals(160.0, vehiculeService.calculTarif(v, 2, VehiculeOffre.WEEKEND), 0.001);
        assertEquals(750.0, vehiculeService.calculTarif(v, 10, VehiculeOffre.LONGUE_DUREE), 0.001);
        assertEquals(2137.5, vehiculeService.calculTarif(v, 30, VehiculeOffre.LONGUE_DUREE), 0.001);
    }

    @Test
    void calculTarifShouldRejectBadArguments() {
        Vehicule v = valid();
        Vehicule sansTarif = new Vehicule();
        assertThrows(IllegalArgumentException.class,
                () -> vehiculeService.calculTarif(v, 0, VehiculeOffre.STANDARD));
        assertThrows(IllegalArgumentException.class,
                () -> vehiculeService.calculTarif(null, 1, VehiculeOffre.STANDARD));
        assertThrows(IllegalArgumentException.class,
                () -> vehiculeService.calculTarif(sansTarif, 1, VehiculeOffre.STANDARD));
        assertThrows(IllegalArgumentException.class,
                () -> vehiculeService.calculTarif(v, 1, null));

        VehiculeServiceImpl sansStrategie = new VehiculeServiceImpl(
                vehiculeRepository, agenceRepository, equipementRepository, Map.of());
        assertThrows(IllegalArgumentException.class,
                () -> sansStrategie.calculTarif(v, 1, VehiculeOffre.STANDARD));
    }

    @Test
    void affecterEtDesaffecterAgence() {
        Vehicule v = withId();
        Agence a = new Agence();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(a));

        vehiculeService.affecterAgence(1L, 2L);
        assertSame(a, v.getAgence());

        vehiculeService.desaffecter(1L);
        assertNull(v.getAgence());

        assertThrows(ResourceNotFoundException.class,
                () -> vehiculeService.affecterAgence(1L, 99L));
    }

    @Test
    void affecterEquipementShouldNotDuplicate() {
        Vehicule v = withId();
        Equipement e = new Equipement();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(v));
        when(equipementRepository.findById(3L)).thenReturn(Optional.of(e));

        vehiculeService.affecterEquipement(1L, 3L);
        vehiculeService.affecterEquipement(1L, 3L);
        assertEquals(1, v.getEquipements().size());

        assertThrows(ResourceNotFoundException.class,
                () -> vehiculeService.affecterEquipement(1L, 99L));
    }

    @Test
    void findMethodsShouldDelegateToRepository() {
        List<Vehicule> list = List.of(valid());
        BigDecimal tarif = BigDecimal.TEN;
        when(vehiculeRepository.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarif))
                .thenReturn(list);
        when(vehiculeRepository.findByAgenceEffectifMin(2)).thenReturn(list);
        when(vehiculeRepository.findAllMarques()).thenReturn(List.of("Peugeot"));
        when(vehiculeRepository.findTarifSuperieurMoyenne()).thenReturn(list);

        assertSame(list, vehiculeService.findByTarifMin(tarif));
        assertSame(list, vehiculeService.findByAgenceEffectifMin(2));
        assertEquals(List.of("Peugeot"), vehiculeService.findMarques());
        assertSame(list, vehiculeService.findTarifSuperieurMoyenne());
    }

    @Test
    void findByImmatriculation() {
        Vehicule v = valid();
        when(vehiculeRepository.findByImmatriculationJpql("1 TUN 1")).thenReturn(Optional.of(v));

        assertSame(v, vehiculeService.findByImmatriculation("1 TUN 1"));
        assertThrows(ResourceNotFoundException.class,
                () -> vehiculeService.findByImmatriculation("absent"));
    }

    @Test
    void createDefaultShouldSaveDefaultVehicle() {
        when(vehiculeRepository.save(any(Vehicule.class))).thenAnswer(i -> i.getArgument(0));
        assertEquals("Inconnue", vehiculeService.createDefault().getMarque());
    }
}