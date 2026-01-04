import org.junit.Test;
import static org.junit.Assert.*;

public class PlayerTest {

    @Test
    public void testPlayerEnumValues() {
        Player[] players = Player.values();
        assertEquals(2, players.length);
        assertEquals(Player.FUGITIVE, players[0]);
        assertEquals(Player.HUNTER, players[1]);
    }

    @Test
    public void testPlayerValueOf() {
        assertEquals(Player.FUGITIVE, Player.valueOf("FUGITIVE"));
        assertEquals(Player.HUNTER, Player.valueOf("HUNTER"));
    }

    @Test
    public void testPlayerEquality() {
        Player p1 = Player.FUGITIVE;
        Player p2 = Player.FUGITIVE;
        assertEquals(p1, p2);
        assertNotEquals(Player.FUGITIVE, Player.HUNTER);
    }
}
