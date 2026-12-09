package tn.esprit.autoloc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculeCount;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // chap 11 : List => détecte 0 (introuvable) et >1 (non unique)
    List<Agence> findAllByNom(String nom);

    // chap 11
    List<Agence> findByAdresseContainingIgnoreCase(String adresse);

    // chap 11 + 12 : DTO avec effectif, nb véhicules, nb employés
    @Query("""
        select new tn.esprit.autoloc.repository.dto.AgenceVehiculeCount(
            a.idAgence, a.nom, a.effectif,
            count(distinct v.idVehicule), count(distinct e.idEmploye))
        from Agence a
        left join a.vehicules v
        left join a.employes e
        group by a.idAgence, a.nom, a.effectif
        order by a.nom
        """)
    List<AgenceVehiculeCount> findAgencesWithVehiculeCount();
}