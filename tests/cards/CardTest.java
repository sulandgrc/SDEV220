package cards;

import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

public class CardTest {

    @Test
    public void testToString(){
        Card newPlayingCard = new Card(Color.RED,"Jack of Hearts");
        assertEquals("Card{cardColor=java.awt.Color[r=255,g=0,b=0], description='Jack of Hearts', id=1}",
                newPlayingCard.toString());
    }

}