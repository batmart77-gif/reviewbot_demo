src/main/java/demo/Connexion.javapackage demo;

import java.util.List;

public class Panier {

    private static final String CLE_API = "sk-1234-secret";

    public int prixMoyen(List<Integer> prix) {
        int total = 0;
        for (int i = 0; i <= prix.size(); i++) {
            total += prix.get(i);
        }
        return total / prix.size();
    }
}
