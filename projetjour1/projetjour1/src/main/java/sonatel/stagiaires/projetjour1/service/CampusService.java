package sonatel.stagiaires.projetjour1.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.Comparator;
import sonatel.stagiaires.projetjour1.models.Etudiant;
import sonatel.stagiaires.projetjour1.models.Inscription;

public class CampusService {
    public double moyenneAge(List<Etudiant> liste){
        if(liste.size() == 0) return 0;
        else{
            double somme = 0; 
            for(Etudiant e : liste){
                somme += e.age();
            }
            return somme / liste.size();
        }
        
    }

    public Map<String, List<Etudiant>> grouperParFiliere(List<Etudiant> liste){
        return liste.stream().collect(Collectors.groupingBy(Etudiant::filiere));

    }

    public List<Inscription> top3ParNote(List<Inscription> liste){
        return liste.stream().sorted(Comparator.comparingDouble(Inscription::note).reversed()).limit(3).toList();
    }

}
