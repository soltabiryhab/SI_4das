package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // étape 7 (Keywords)
    List<Vehicule> findByTarifJournalierGreaterThanEqualOrderByTarifJournalierDesc(BigDecimal tarif);

    // étape 10 (JPQL)
    @Query("select v from Vehicule v where v.immatriculation = :immatriculation")
    Optional<Vehicule> findByImmatriculationJpql(@Param("immatriculation") String immatriculation);

    // étape 11
    @Query("select v from Vehicule v where v.agence.effectif >= :effectif")
    List<Vehicule> findByAgenceEffectifMin(@Param("effectif") int effectif);

    // étape 12
    @Query("select distinct v.marque from Vehicule v order by v.marque")
    List<String> findAllMarques();

    // étape 13
    @Query("""
        select v from Vehicule v
        where v.tarifJournalier > (select avg(v2.tarifJournalier) from Vehicule v2)
        order by v.tarifJournalier desc
        """)
    List<Vehicule> findTarifSuperieurMoyenne();
}