import java.util.Random;

public class Laby {
    public static int[][] plateau() {
        Random rd = new Random();
        int[][] plateau = new int[7][7];


        // initialisation du tableaux !
        for (int ligne = 0; ligne < plateau.length; ligne++) {
            for (int colonne = 0; colonne < plateau[ligne].length; colonne++) {
                plateau[ligne][colonne] = 0 ;
            }
        }

        //position des tuiles !
        plateau = Tuile.placementTuile(plateau);

        return plateau;
    }
}


