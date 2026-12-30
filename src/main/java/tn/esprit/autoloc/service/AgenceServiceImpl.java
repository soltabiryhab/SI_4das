
package tn.esprit.autoloc.service;

import org.springframework.context.annotation.Primary;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.exception.MultipleResultsException;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.io.AgenceReporterFactory;
import tn.esprit.autoloc.io.IAgenceReporter;
import tn.esprit.autoloc.io.ReportBehavior;
import tn.esprit.autoloc.io.ReportType;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.dto.AgenceVehiculeCount;
import tn.esprit.autoloc.utils.Utils;

import java.util.List;

@Service
@Primary
public class AgenceServiceImpl extends GenericServiceImpl<Agence, Long>
        implements IAgenceService, IAgenceSimulationService, IAgenceEmployeService {

    private final IAgenceRepository agenceRepository;
    private final IVehiculeService vehiculeService;
    private final IEmployeeService employeService;

    public AgenceServiceImpl(
            IAgenceRepository repository,
            IVehiculeService vehiculeService,
            IEmployeeService employeService) {

        super(repository);
        this.agenceRepository = repository;
        this.vehiculeService = vehiculeService;
        this.employeService = employeService;
    }

    // ---------- Méthodes générales ----------

    @Override
    public boolean check(Agence agence, boolean isNew) {
        return agence != null
                && Utils.isNotEmpty(agence.getNom())
                && Utils.isNotEmpty(agence.getAdresse())
                && (!isNew || agence.getIdAgence() == null);
    }

    @Override
    public String getEntityName() {
        return "Agence";
    }

    @Override
    public Long getId(Agence entity) {
        return entity.getIdAgence();
    }

    @Override
    public void setFields(Agence source, Agence target) {
        target.setNom(source.getNom());
        target.setAdresse(source.getAdresse());
        target.setVille(source.getVille());
        target.setTelephone(source.getTelephone());
    }

    @Override
    public boolean hasVehicles(Long id) {
        Agence agence = findById(id);

        return agence.getVehicules() != null
                && !agence.getVehicules().isEmpty();
    }

    // ---------- Chapitre 8 : Simulation ----------

    @Override
    @ReportBehavior(type = ReportType.STRING)
    @Transactional(readOnly = true)
    public String simuler(Long id, int jours, VehiculeOffre offre) {

        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);

        Agence agence = findById(id);

        reporter.putHeader(
                "Agence #" + agence.getIdAgence()
                        + " | " + agence.getNom()
                        + " | Tel: " + agence.getTelephone()
        );

        double total = agence.getVehicules().stream()
                .mapToDouble(v -> vehiculeService.calculTarif(v, jours, offre))
                .sum();

        reporter.putTarif("\nTotal tarifs : " + total);

        return reporter.getString();
    }

    // ---------- Chapitre 9 : Mise à jour avec employés ----------

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Agence updateAvecEmployes(Long id, Agence data) {

        // 1. Récupérer l'agence existante
        Agence agence = findById(id);

        // 2. Vérifier les données
        if (!check(data, false)) {
            throw new IllegalArgumentException(
                    "Les données de " + getEntityName() + " sont invalides"
            );
        }

        // 3. Mettre à jour les informations de l'agence
        setFields(data, agence);

        // 4. Récupérer les nouveaux employés
        List<Employe> nouveaux = data.getEmployes();

        // 5. Ajouter les employés
        for (Employe e : nouveaux) {
            agence.addEmploye(e);
            employeService.create(e);
        }

        // 6. Mettre à jour l'effectif
        agence.setEffectif(agence.getEffectif() + nouveaux.size());

        // 7. Sauvegarder l'agence
        return repository.save(agence);
    }

    // ---------- Chapitre 11 : Recherche ----------

    @Override
    public Agence findByNom(String nom) {

        List<Agence> result = agenceRepository.findAllByNom(nom);

        if (result.isEmpty()) {
            throw new ResourceNotFoundException("Agence", "nom", nom);
        }

        if (result.size() > 1) {
            throw new MultipleResultsException(
                    "Agence", "nom", nom, result.size()
            );
        }

        return result.get(0);
    }

    @Override
    public List<Agence> findByAdresse(String adresse) {
        return agenceRepository.findByAdresseContainingIgnoreCase(adresse);
    }

    @Override
    public List<AgenceVehiculeCount> findAgencesWithVehiculeCount() {
        return agenceRepository.findAgencesWithVehiculeCount();
    }

    // ---------- Chapitre 12 : Rapport périodique ----------

    @Override
    @ReportBehavior(type = ReportType.LOGGER)
    @Scheduled(fixedRate = 15_000)
    @Transactional(readOnly = true)
    public void checkEffectif() {

        IAgenceReporter reporter = AgenceReporterFactory.createReport(this);

        reporter.putHeader("=== Verification de l'effectif en cours ===");

        int incoherences = 0;

        List<AgenceVehiculeCount> agences =
                agenceRepository.findAgencesWithVehiculeCount();

        for (AgenceVehiculeCount a : agences) {

            if (a.effectif() != a.nbEmployes()) {

                reporter.putEffectif(
                        "Incoherence : agence '" + a.nom()
                                + "' (id=" + a.idAgence() + ")"
                                + " effectif=" + a.effectif()
                                + " mais " + a.nbEmployes() + " employe(s)"
                );

                incoherences++;
            }
        }

        if (incoherences == 0) {
            reporter.putEffectif("Aucune incoherence detectee.");
        }
    }
}
