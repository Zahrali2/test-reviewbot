package exemples;

/**
 * Exemple propre : méthodes courtes et branches explicites.
 */
public class Clean2 {
    public int sum(int first, int second) {
        return first + second;
    }

    public boolean isEven(int number) {
        return number % 2 == 0;
    }

    public String describeSign(int number) {
        if (number > 0) {
            return "positif";
        }
        if (number < 0) {
            return "negatif";
        }
        return "zero";
    }
}
