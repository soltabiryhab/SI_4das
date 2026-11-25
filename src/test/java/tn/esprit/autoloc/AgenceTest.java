package tn.esprit.autoloc;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@Disabled("Tests des anciens ateliers")
@SpringBootTest
class AgenceTest {

    @Autowired
    private IAgenceService agenceService;

    @Test
    void createAgence() {
        Agence a = new Agence();
        a.setNom("Agence Test");
        a.setAdresse("Tunis");
        a.setVille("Tunis");
        a.setTelephone("71000000");
        Agence saved = agenceService.create(a);
        assertNotNull(saved.getIdAgence());
    }
}