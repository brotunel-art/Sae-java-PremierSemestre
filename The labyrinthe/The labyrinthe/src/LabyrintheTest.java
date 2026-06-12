import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;

public class LabyrintheTest {

    //déplacement des joueur


    //décalage du joueur
    @Test
    public void testDecalageJoueurSimplifie() {
        int[][] plateau = new int[7][7];
        plateau[0][0] = 1;
        plateau[1][0] = 0;


        int joueur = plateau[0][0];
        plateau[0][0] = 0;
        plateau[1][0] = joueur;

        assertEquals(0, plateau[0][0]);
        assertEquals(1, plateau[1][0]);

        plateau[1][0] = 0;
        plateau[0][0] = joueur;

        assertEquals(1, plateau[0][0]);
        assertEquals(0, plateau[1][0]);
    }



    //détection des murs
    @Test
    public void testMurDetection() {
        int[][] plateau = new int[7][7];
        plateau[3][3] = 5;
        plateau[3][4] = 5;

        assertTrue(Méthodes.MurD(plateau, 3, 3, plateau));
        assertTrue(Méthodes.MurQ(plateau, 3, 4, plateau));
        assertTrue(Méthodes.MurZ(plateau, 0, 3, plateau));
        assertTrue(Méthodes.MurS(plateau, 6, 3, plateau));
    }

    //conversion plateau et tresors
    @Test
    public void testPlateauConvertionTresors() {
        int[][] plateau = new int[7][7];
        plateau[1][1] = 15;
        plateau[1][2] = 16;
        plateau[1][3] = 17;
        plateau[1][4] = 18;
        plateau[2][1] = 19;
        plateau[2][2] = 20;
        plateau[2][3] = 21;
        plateau[2][4] = 22;
        plateau[3][3] = 1;

        char[][] converted = PlateauJoueur.plateauConvertion(plateau);


        assertEquals('D', converted[1][1]);
        assertEquals('C', converted[1][2]);
        assertEquals('P', converted[1][3]);
        assertEquals('R', converted[1][4]);
        assertEquals('F', converted[2][1]);
        assertEquals('E', converted[2][2]);
        assertEquals('N', converted[2][3]);
        assertEquals('O', converted[2][4]);


        assertEquals('@', converted[3][3]);
        assertEquals('.', converted[0][0]);
    }

    //conversion tuile
    @Test
    public void testTuileStringConvertion() {
        assertEquals("│", Tuile.tuileStringConvertion(5));
        assertEquals("──", Tuile.tuileStringConvertion(6));
        assertEquals("└", Tuile.tuileStringConvertion(7));
        assertEquals("┘", Tuile.tuileStringConvertion(8));
        assertEquals("┌", Tuile.tuileStringConvertion(9));
        assertEquals("┐", Tuile.tuileStringConvertion(10));
        assertEquals("┬", Tuile.tuileStringConvertion(11));
        assertEquals("┴", Tuile.tuileStringConvertion(12));
        assertEquals("├", Tuile.tuileStringConvertion(13));
        assertEquals("┤", Tuile.tuileStringConvertion(14));
    }

    //ça c'est pour affichage des trésor
    @Test
    public void testTresorListManagement() {
        List<Integer> tresors = new ArrayList<>(Arrays.asList(15,16,17,18));
        Tresor.afficherTresors("TestJoueur", tresors);
        assertEquals(4, tresors.size());

        // pour enlevé un tresor trouver
        tresors.remove(Integer.valueOf(16));
        assertFalse(tresors.contains(16));
        assertEquals(3, tresors.size());
    }
}
