package demo;

import java.util.List;
import java.util.Objects;

public final class Moyenne {

    private Moyenne() {
    }

    /** Renvoie la moyenne des notes, ou 0 si la liste est vide. */
    public static double calculer(List<Integer> notes) {
        Objects.requireNonNull(notes);
        return notes.stream().mapToInt(Integer::intValue).average().orElse(0);
    }
}
