package tn.esprit.autoloc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    // étape 17
    @Query("""
        select c from Contrat c
        where extract(year from c.dateSignature) = extract(year from current_date)
        """)
    List<Contrat> findSignedThisYear();
}