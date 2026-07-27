package sonatel.stagiaires.projetjour1.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import sonatel.stagiaires.projetjour1.models.Cours;
import sonatel.stagiaires.projetjour1.models.Etudiant;
import sonatel.stagiaires.projetjour1.models.Inscription;

public class CampusServiceTest {
    private final CampusService service = new CampusService();

    @Test
    void testMoyenneAge() {
        List<Etudiant> etudiants = List.of(
                new Etudiant("1", "Ndong", "Fatou", 20, "GIT"),
                new Etudiant("2", "Seck", "Aissatou", 22, "Aero"),
                new Etudiant("3", "Dieng", "Khadija", 21, "GIT")
        );
        double moyenne = service.moyenneAge(etudiants);
        // Add assertions to verify the expected result
        assertEquals(21.0, moyenne);
    }

    @Test
    void testGrouperParFiliere(){
        List<Etudiant> liste = List.of(
                new Etudiant("1", "Ndong", "Fatou", 20, "GIT"),
                new Etudiant("2", "Seck", "Aissatou", 22, "Aero"),
                new Etudiant("3", "Dieng", "Khadija", 21, "GIT")
        );
        Map<String, List<Etudiant>> groupe = service.grouperParFiliere(liste);
        // Add assertions to verify the expected result
        assertEquals(2, groupe.get("GIT").size());
        assertEquals(1, groupe.get("Aero").size());
    }

    @Test
    void testTop3ParNote() {
        List<Inscription> inscriptions = List.of(
                new Inscription(new Etudiant("1", "Ndong", "Fatou", 20, "GIT"), new Cours(1, "Math", 3), 15.0),
                new Inscription(new Etudiant("2", "Seck", "Aissatou", 22, "Aero"), new Cours(2, "Physics", 4), 18.0),
                new Inscription(new Etudiant("3", "Dieng", "Khadija", 21, "GIT"), new Cours(3, "Chemistry", 2), 12.0),
                new Inscription(new Etudiant("4", "Fall", "Moussa", 23, "GIT"), new Cours(4, "Biology", 3), 20.0)
        );
        List<Inscription> top3 = service.top3ParNote(inscriptions);
        // Add assertions to verify the expected result
        assertEquals(3, top3.size());
        assertEquals(20.0, top3.get(0).note());
        assertEquals(18.0, top3.get(1).note());
        assertEquals(15.0, top3.get(2).note());
    }

}
