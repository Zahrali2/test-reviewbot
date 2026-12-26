package exemples;

/*
 * Classe conçue pour illustrer une couverture JaCoCo incomplète :
 * certaines branches ne seront pas couvertes par les tests fournis.
 */
public class JacocoBad1 {

    public int absoluteValue(int number) {
        if (number >= 0) {
            return number;
        } else {
            return -number; // Branche à ne pas tester pour obtenir une couverture incomplète
        }
    }

    public String classify(int number) {
        if (number > 100) {
            return "grand";
        }
        if (number < 0) {
            return "negatif";
        }
        return "normal";
    }
}
