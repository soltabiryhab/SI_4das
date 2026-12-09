package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.calcul.OffreStrategy;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.utils.Utils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;

@Service
public class VehiculeServiceImpl extends GenericServiceImpl<Vehicule, Long>
        implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final Map<String, OffreStrategy> strategies;

    public VehiculeServiceImpl(
            IVehiculeRepository repository,
            IAgenceRepository agenceRepository,
            IEquipementRepository equipementRepository,
            Map<String, OffreStrategy> strategies) {

        super(repository);
        this.vehiculeRepository = repository;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
        this.strategies = strategies;
    }

    @Override
    public boolean check(Vehicule v, boolean isNew) {
        return v != null
                && Utils.isNotEmpty(v.getMarque())
                && (!isNew || v.getIdVehicule() == null);
    }

    @Override
    public String getEntityName() {
        return "Vehicule";
    }

    @Override
    public Long getId(Vehicule entity) {
        return entity.getIdVehicule();
    }

    @Override
    public void setFields(Vehicule source, Vehicule target) {
        target.setMarque(source.getMarque());
        target.setModele(source.getModele());
        target.setImmatriculation(source.getImmatriculation());
        target.setCategorie(source.getCategorie());
        target.setTarifJournalier(source.getTarifJournalier());
        target.setStatut(source.getStatut());
    }

    @Override
    public double calculTarif(Vehicule v, int jours, VehiculeOffre offre) {

        if (jours <= 0) {
            throw new IllegalArgumentException("Le nombre de jours doit être positif");
        }

        if (v == null || v.getTarifJournalier() == null) {
            throw new IllegalArgumentException("Le véhicule ou son tarif est invalide");
        }

        if (offre == null) {
            throw new IllegalArgumentException("L'offre ne doit pas être null");
        }

        OffreStrategy strategy = strategies.get(offre.getBeanName());

        if (strategy == null) {
            throw new IllegalArgumentException("Aucune stratégie trouvée pour cette offre");
        }

        return strategy.calculer(v.getTarifJournalier().doubleValue(), jours);
    }

    @Override
    @Transactional
    public void desaffecter(Long id) {
        Vehicule vehicule = findById(id);
        vehicule.setAgence(null);
    }

    @Override
    @Transactional
    public void affecterAgence(Long vehiculeId, Long agenceId) {

        Vehicule vehicule = findById(vehiculeId);

        var agence = agenceRepository.findById(agenceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Agence", agenceId.toString()));

        vehicule.setAgence(agence);
    }

    @Override
    @Transactional
    public void affecterEquipement(Long vehiculeId, Long equipementId) {

        Vehicule vehicule = findById(vehiculeId);

        Equipement equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Equipement", equipementId.toString()));

        if (vehicule.getEquipements().contains(equipement)) {
            return;
        }

        vehicule.getEquipements().add(equipement);
    }

    // ---------- Chapitre 11 ----------

    @Override
    public List<Vehicule> findByTarifMin(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(tarif);
    }

    @Override
    public Vehicule findByImmatriculation(String immatriculation) {
        return vehiculeRepository.findByImmatriculationJpql(immatriculation)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", "immatriculation", immatriculation));
    }

    @Override
    public List<Vehicule> findByAgenceEffectifMin(int effectif) {
        return vehiculeRepository.findByAgenceEffectifMin(effectif);
    }

    @Override
    public List<String> findMarques() {
        return vehiculeRepository.findAllMarques();
    }

    @Override
    public List<Vehicule> findTarifSuperieurMoyenne() {
        return vehiculeRepository.findTarifSuperieurMoyenne();
    }

    @Override
    @Transactional
    public Vehicule createDefault() {
        LocalDate today = LocalDate.now(ZoneId.systemDefault());
        Vehicule v = new Vehicule();
        // date du jour dans l'immatriculation, compatible avec le format du DTO : "343 TUN 2026"
        v.setImmatriculation(String.format("%03d TUN %d", today.getDayOfYear(), today.getYear()));
        v.setMarque("Inconnue");
        v.setModele("Inconnu");
        v.setCategorie(CategorieVehicule.ECONOMIQUE);
        v.setTarifJournalier(BigDecimal.ONE);
        v.setStatut(StatutVehicule.DISPONIBLE);
        return vehiculeRepository.save(v);
    }
}