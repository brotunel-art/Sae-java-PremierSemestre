public class PlateauJoueur {


    public static int[][] plateauJoueur1(int[][] plateauMap) {

        int[][] plateauJ1 = new int[plateauMap.length][plateauMap[0].length];

        for (int ligne = 0; ligne < plateauMap.length; ligne++) {
            for (int colonne = 0; colonne < plateauMap[ligne].length; colonne++) {
                plateauJ1[ligne][colonne] = 0;
            }
        }

        //coordonner des joueurs !
        plateauJ1[0][0] = 1; //  en haut gauche

        plateauJ1 = Tresor.placementTresorjoueur1(plateauJ1);

        return plateauJ1;
    }


    public static int[][] plateauJoueur2(int[][] plateauMap) {

        int[][] plateauJ2 = new int[plateauMap.length][plateauMap[0].length];

        for (int ligne = 0; ligne < plateauMap.length; ligne++) {
            for (int colonne = 0; colonne < plateauMap[ligne].length; colonne++) {
                plateauJ2[ligne][colonne] = 0;
            }
        }
        //coordonner des joueurs !
        plateauJ2[6][6] = 2; //  en haut gauche

        plateauJ2 = Tresor.placementTresorjoueur2(plateauJ2);


        return plateauJ2;
    }



    public static int[][] plateauTresor1(int[][] plateauJ1){
        int[][] plateauT1 = new int[plateauJ1.length][plateauJ1[0].length];

        for (int ligne = 0; ligne < plateauJ1.length; ligne++) {
            for (int colonne = 0; colonne < plateauJ1[ligne].length; colonne++) {
                plateauT1[ligne][colonne] = plateauJ1[ligne][colonne];
            }
        }

        return plateauT1;
    }


    public static int[][] plateauTresor2(int[][] plateauJ2){
        int[][] plateauT2 = new int[plateauJ2.length][plateauJ2[0].length];

        for (int ligne = 0; ligne < plateauJ2.length; ligne++) {
            for (int colonne = 0; colonne < plateauJ2[ligne].length; colonne++) {
                plateauT2[ligne][colonne] = plateauJ2[ligne][colonne];
            }
        }

        return plateauT2;
    }











    public static char[][] plateauConvertion(int[][] plateauJ) {

        char[][] laby = new char[plateauJ.length][plateauJ[0].length];

        for (int ligne = 0; ligne < plateauJ.length; ligne++) {
            for (int colonne = 0; colonne < plateauJ[ligne].length; colonne++) {

                if (plateauJ[ligne][colonne] == 0 || plateauJ[ligne][colonne] == 9) {
                    laby[ligne][colonne] = '.';
                } else if (plateauJ[ligne][colonne] == 1) {
                    laby[ligne][colonne] = '@';
                } else if (plateauJ[ligne][colonne] == 2) {
                    laby[ligne][colonne] = '@';
                } else if (plateauJ[ligne][colonne] == 3) {
                    laby[ligne][colonne] = '@';
                } else if (plateauJ[ligne][colonne] == 4) {
                    laby[ligne][colonne] = '@';
                } else if (plateauJ[ligne][colonne] == 5) {
                        laby[ligne][colonne] = '#';
                } else if (plateauJ[ligne][colonne] == 15) {
                    laby[ligne][colonne] = 'D';
                } else if (plateauJ[ligne][colonne] == 16) {
                    laby[ligne][colonne] = 'C';
                } else if (plateauJ[ligne][colonne] == 17) {
                    laby[ligne][colonne] = 'P';
                } else if (plateauJ[ligne][colonne] == 18) {
                    laby[ligne][colonne] = 'R';
                } else if (plateauJ[ligne][colonne] == 19) {
                    laby[ligne][colonne] = 'F';
                } else if (plateauJ[ligne][colonne] == 20) {
                    laby[ligne][colonne] = 'E';
                } else if (plateauJ[ligne][colonne] == 21) {
                    laby[ligne][colonne] = 'N';
                } else if (plateauJ[ligne][colonne] == 22) {
                    laby[ligne][colonne] = 'O';
                }
            }
        }
        return laby;
    }

}
