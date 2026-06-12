import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Tresor {


    public static int[][] placementTresorjoueur1(int[][] plateauT) {
        Random rd = new Random();


        int[] valeurs = {15,16,17,18};


        int nbTresor = 0;

        while (nbTresor < 4) {
            int x = rd.nextInt(5) + 1;
            int y = rd.nextInt(5) + 1;

            if (plateauT[x][y] == 0) {
                plateauT[x][y] = valeurs[nbTresor];
                nbTresor++;
            }
        }

        return plateauT;
    }

    public static int[][] placementTresorjoueur2(int[][] plateauT) {
        Random rd = new Random();


        int[] valeurs = {19,20,21,22};

        int nbTresor = 0;

        while (nbTresor < 4) {
            int x = rd.nextInt(5) + 1;
            int y = rd.nextInt(5) + 1;

            if (plateauT[x][y] == 0) {
                plateauT[x][y] = valeurs[nbTresor];
                nbTresor++;
            }
        }

        return plateauT;
    }


    // Convertit un nombre de trésor en caractère
    public static char tresorConvertion(int tresor) {
        switch(tresor) {
            case 15:
                return 'D';

            case 16:
                return 'C';

            case 17:
                return 'P';

            case 18:
                return 'R';

            case 19:
                return 'F';

            case 20:
                return 'E';

            case 21:
                return 'N';

            case 22:
                return 'O';

            default:
                return '?';
        }
    }

    public static void afficherTresors(String pseudo, List<Integer> tresors) {
        System.out.print("Trésors de " + pseudo + " : ");
        for (int t : tresors) {
            System.out.print(tresorConvertion(t) + " ");
        }
        System.out.println();
    }


}

