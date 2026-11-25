package tn.esprit.autoloc;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.service.IAgenceService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Disabled("Tests des anciens ateliers")
@SpringBootTest
class AgenceServiceTest {

    @Autowired
    private IAgenceService agenceService;

    @Test
    void createAgence() {
        Agence agence = new Agence();
        agence.setNom("Agence Test");
        agence.setAdresse("Adresse Test");
        agence.setVille("Tunis");
        agence.setTelephone("71000000");

        Agence created = agenceService.create(agence);

        assertNotNull(created);
        assertNotNull(created.getIdAgence());
        assertEquals("Agence Test", created.getNom());
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        assertThrows(
                ResourceNotFoundException.class,
                () -> agenceService.findById(99999L)
        );
    }
}