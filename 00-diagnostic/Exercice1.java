import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Exercice1 {
    //affiche le **chiffre d'affaires total par produit**,
    //trié du plus élevé au plus faible. 
    //Pour l'instant, ignorer la ligne dont la quantité est vide.

    public static void main(String[] args) {

        Path chemin = Path.of("ventes.csv");
        Map<String, BigDecimal> produitCA = new HashMap<>();
        List<Map.Entry<String, BigDecimal>> classement = new ArrayList<>();

        try {
            List<String> lignes = Files.readAllLines(chemin);

            lignes.remove(0);

            for (String ligne : lignes){

                try {
                    String[] morceaux = ligne.split(",");
                    BigDecimal chiffreAffaire;
                    BigDecimal quantite = new BigDecimal(morceaux[2]);
                    BigDecimal prix     = new BigDecimal(morceaux[3]);
                    String produit = morceaux[1].toUpperCase();

                    chiffreAffaire = quantite.multiply(prix);
                    
                    if (produitCA.containsKey(produit)) {

                        BigDecimal totalActuel = produitCA.get(produit);
                        produitCA.put(produit, totalActuel.add(chiffreAffaire));
                    }
                    else {
                        produitCA.put(produit, chiffreAffaire);
                    }
                    
                } catch (NumberFormatException e) {
                    System.out.println("Ligne " + ligne + " ignorée. Erreur : " + e);
                }
                
            }

            classement.addAll(produitCA.entrySet());
            classement.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        } catch (IOException e) {
            System.out.println(e);
        }

        for(Map.Entry<String, BigDecimal> produitTotal : classement){
            System.out.println(produitTotal.getKey() + " : " + produitTotal.getValue());
        }
        
    }

}
