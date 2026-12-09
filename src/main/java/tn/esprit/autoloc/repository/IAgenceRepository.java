package tn.esprit.autoloc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.repository.dto.AgenceVehiculeCount;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // étape 3 : List => on détecte 0 (introuvable) et >1 (non unique)
    List<Agence> findAllByNom(String nom);

    // étape 6
    List<Agence> findByAdresseContainingIgnoreCase(String adresse);

    // étape 15 (DTO de l'étape 14)
    @Query("""
        select new tn.esprit.autoloc.repository.dto.AgenceVehiculeCount(a.idAgence, a.nom, count(v))
        from Agence a
        left join a.vehicules v
        group by a.idAgence, a.nom
        order by a.nom
        """)
    List<AgenceVehiculeCount> findAgencesWithVehiculeCount();
}