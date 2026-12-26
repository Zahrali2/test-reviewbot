package exemples;

import java.util.ArrayList; // Import inutilisé
import java.util.List;

public class CheckstyleBad1 {
    private int value=1;

    public CheckstyleBad1(int value){this.value=value;}

    public int getValue( ){
        return value;
    }

    public void setValue(int value) {
        this.value=value;
    }
}
