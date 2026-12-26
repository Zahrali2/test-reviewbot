package exemples;

/*
 * Classe conçue pour illustrer des lignes et branches non couvertes.
 */
public class JacocoBad2 {

    public String greeting(String name) {
        if (name == null || name.isBlank()) {
            return "Bonjour inconnu";
        }
        return "Bonjour " + name;
    }

    public int divide(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("division par zéro");
        }
        return numerator / denominator;
    }

    public void logMessage(boolean enabled) {
        if (enabled) {
            System.out.println("Message activé");
        }
    }
}
