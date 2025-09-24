package cards;
import java.awt.*;
public class Card extends Object {
    // instance fields
    // color - data types
    private Color cardColor;
    // description - data types
    private String description;
    // numerical unique identifier for my card - data types
    private int id;

    // static field is shared among all Card objects
    private static int idGenerator = 1;

    // only a parameterized constructor
    // no default constructor exists now
    public Card(Color cardColor, String description) {
        this.cardColor = cardColor;
        this.description = description;
        this.id = idGenerator++;
    }

    @Override
    public String toString() {
        return "Card{" +
                "cardColor=" + cardColor +
                ", description='" + description + "'" +
                ", id=" + id +
                "}";
    }


}
