package demo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Lecture {

    public String lire(Path chemin) {
        try {
            return Files.readString(chemin);
        } catch (IOException e) {
            // on ignore l'erreur
        }
        return "";
    }
}
