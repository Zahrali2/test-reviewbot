package exemples;

/**
 * Exemple propre : classe simple avec conventions de nommage et formatage.
 */
public class Clean1 {
    private final String name;

    public Clean1(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean hasName() {
        return name != null && !name.isBlank();
    }
}
