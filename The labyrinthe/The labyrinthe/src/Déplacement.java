import java.util.Random;
import java.util.Scanner;

public class Déplacement {

    static int dernierX;
    static int dernierY;

    public static int[][] plateau(int[][] plateau, int[] tuileDisponible) {

        Scanner sc = new Scanner(System.in);
        int x, y;

        do {
            System.out.print("x : ");
            x = sc.nextInt();
            System.out.print("y : ");
            y = sc.nextInt();
        } while (!(
                (x == 1 && y == 0) || (x == 3 && y == 0) || (x == 5 && y == 0) || (x == 1 && y == 6) || (x == 3 && y == 6) || (x == 5 && y == 6) || (x == 0 && y == 1) || (x == 0 && y == 3) || (x == 0 && y == 5) || (x == 6 && y == 1) || (x == 6 && y == 3) || (x == 6 && y == 5)
        ));

        dernierX = x;
        dernierY = y;

        int tuileSortante;


        if (x == 0) {
            tuileSortante = plateau[6][y];
            for (int i = 6; i > 0; i--) {
                plateau[i][y] = plateau[i - 1][y];
            }
            plateau[0][y] = tuileDisponible[0];

        } else if (x == 6) {
            tuileSortante = plateau[0][y];
            for (int i = 0; i < 6; i++) {
                plateau[i][y] = plateau[i + 1][y];
            }
            plateau[6][y] = tuileDisponible[0];
        } else if (y == 0) {
            tuileSortante = plateau[x][6];
            for (int i = 6; i > 0; i--)
                plateau[x][i] = plateau[x][i - 1];
            plateau[x][0] = tuileDisponible[0];
        } else {
            tuileSortante = plateau[x][0];
            for (int i = 0; i < 6; i++)
                plateau[x][i] = plateau[x][i + 1];
            plateau[x][6] = tuileDisponible[0];
        }

        tuileDisponible[0] = tuileSortante;

        return plateau;
    }

    public static int[][] decalageJoueur(int[][] pj, int x, int y) {

        if (x == 0) {
            int pivot = pj[6][y];
            for (int i = 6; i > 0; i--) {
                pj[i][y] = pj[i - 1][y];
            }
            pj[0][y] = pivot;
        }

        else if (x == 6) {
            int pivot = pj[0][y];
            for (int i = 0; i < 6; i++) {
                pj[i][y] = pj[i + 1][y];
            }
            pj[6][y] = pivot;
        }

        else if (y == 0) {
            int pivot = pj[x][6];
            for (int i = 6; i > 0; i--) {
                pj[x][i] = pj[x][i - 1];
            }
            pj[x][0] = pivot;
        }

        else if (y == 6) {
            int pivot = pj[x][0];
            for (int i = 0; i < 6; i++) {
                pj[x][i] = pj[x][i + 1];
            }
            pj[x][6] = pivot;
        }

        return pj;
    }






    public static int[][] plateauJoueur1(int[][] plateaudujoueur, int[][] plateauLabyNouveaux) {
        Scanner sc = new Scanner(System.in);

        System.out.println("  z");
        System.out.println("q " + "s " + "d ");
        System.out.println("entrer [t] pour terminer le déplacement ! ");
        System.out.print("Entre une direction :");
        boolean bouger = true;

        while (bouger) {
            char direction = sc.next().charAt(0);

            if (direction == 'd') {
                boolean deplace = false;
                for (int x = 0; x < plateaudujoueur.length && !deplace; x++) {
                    for (int y = 0; y < plateaudujoueur[x].length && !deplace; y++) {
                        if (plateaudujoueur[x][y] == 1) {
                            plateaudujoueur[x][y] = 0;

                            boolean mur = Méthodes.MurD(plateaudujoueur, x, y, plateauLabyNouveaux);
                            if (mur == false) {
                                if (plateaudujoueur[x][y] == 0) {
                                    plateaudujoueur[x][y + 1] = 1;
                                }
                            } else {
                                System.out.print("impossible mur !!");
                                System.out.println();
                                plateaudujoueur[x][y] = 1;
                                mur = false;
                            }
                            deplace = true;

                        }
                    }
                }
            }
            if (direction == 'q') {
                boolean deplace = false;
                for (int x = 0; x < plateaudujoueur.length && !deplace; x++) {
                    for (int y = 0; y < plateaudujoueur[x].length && !deplace; y++) {
                        if (plateaudujoueur[x][y] == 1) {
                            plateaudujoueur[x][y] = 0;

                            boolean mur = Méthodes.MurQ(plateaudujoueur, x, y, plateauLabyNouveaux);

                            if (mur == false) {
                                if (plateaudujoueur[x][y] == 0) {
                                    plateaudujoueur[x][y - 1] = 1;
                                }
                            } else {
                                System.out.print("impossible mur !!");
                                System.out.println();
                                plateaudujoueur[x][y] = 1;
                                mur = false;
                            }

                            deplace = true;
                        }
                    }
                }
            }
            if (direction == 'z') {
                boolean deplace = false;
                for (int x = 0; x < plateaudujoueur.length && !deplace; x++) {
                    for (int y = 0; y < plateaudujoueur[x].length && !deplace; y++) {
                        if (plateaudujoueur[x][y] == 1) {
                            plateaudujoueur[x][y] = 0;

                            boolean mur = Méthodes.MurZ(plateaudujoueur, x, y, plateauLabyNouveaux);

                            if (mur == false) {
                                if (plateaudujoueur[x][y] == 0) {
                                    plateaudujoueur[x - 1][y] = 1;
                                }
                            } else {
                                System.out.print("impossible mur !!");
                                System.out.println();
                                plateaudujoueur[x][y] = 1;
                                mur = false;
                            }

                            deplace = true;
                        }
                    }
                }
            }
            if (direction == 's') {
                boolean deplace = false;
                for (int x = 0; x < plateaudujoueur.length && !deplace; x++) {
                    for (int y = 0; y < plateaudujoueur[x].length && !deplace; y++) {
                        if (plateaudujoueur[x][y] == 1) {
                            plateaudujoueur[x][y] = 0;

                            boolean mur = Méthodes.MurS(plateaudujoueur, x, y, plateauLabyNouveaux);
                            if (mur == false) {
                                if (plateaudujoueur[x][y] == 0) {
                                    plateaudujoueur[x + 1][y] = 1;
                                }
                            } else {
                                System.out.print("impossible mur !!");
                                System.out.println();
                                plateaudujoueur[x][y] = 1;
                                mur = false;
                            }

                            deplace = true;
                        }
                    }
                }
            }


            if (direction == 't') {
                for (int x = 0; x < plateaudujoueur.length; x++) {
                    for (int y = 0; y < plateaudujoueur[x].length; y++) {
                        if (plateaudujoueur[x][y] == 1) {
                            plateaudujoueur[x][y] = 5;
                            System.out.println("déplacement terminer !");
                        }
                    }
                }
            }
            bouger = false; // on sort de la boucle
        }
        return plateaudujoueur;
    }



    public static int[][] plateauJoueur2(int[][] plateaudujoueur2, int[][] plateauLabyNouveaux) {
        Scanner sc = new Scanner(System.in);

        System.out.println("  z");
        System.out.println("q " + "s " + "d ");
        System.out.println("entrer [t] pour terminer le déplacement ! ");
        System.out.print("Entre une direction :");
        boolean bouger = true;

        while (bouger) {
            char direction = sc.next().charAt(0);

            if (direction == 'd') {
                boolean deplace = false;
                for (int x = 0; x < plateaudujoueur2.length && !deplace; x++) {
                    for (int y = 0; y < plateaudujoueur2[x].length && !deplace; y++) {
                        if (plateaudujoueur2[x][y] == 2) {
                            plateaudujoueur2[x][y] = 0;

                            boolean mur = Méthodes.MurD(plateaudujoueur2, x, y, plateauLabyNouveaux);
                            if (mur == false) {
                                if (plateaudujoueur2[x][y] == 0) {
                                    plateaudujoueur2[x][y + 1] = 2;
                                }
                            } else {
                                System.out.print("impossible mur !!");
                                System.out.println();
                                plateaudujoueur2[x][y] = 2;
                                mur = false;
                            }
                            deplace = true;

                        }
                    }
                }
            }
            if (direction == 'q') {
                boolean deplace = false;
                for (int x = 0; x < plateaudujoueur2.length && !deplace; x++) {
                    for (int y = 0; y < plateaudujoueur2[x].length && !deplace; y++) {
                        if (plateaudujoueur2[x][y] == 2) {
                            plateaudujoueur2[x][y] = 0;

                            boolean mur = Méthodes.MurQ(plateaudujoueur2, x, y, plateauLabyNouveaux);

                            if (mur == false) {
                                if (plateaudujoueur2[x][y] == 0) {
                                    plateaudujoueur2[x][y - 1] = 2;
                                }
                            } else {
                                System.out.print("impossible mur !!");
                                System.out.println();
                                plateaudujoueur2[x][y] = 2;
                                mur = false;
                            }

                            deplace = true;
                        }
                    }
                }
            }
            if (direction == 'z') {
                boolean deplace = false;
                for (int x = 0; x < plateaudujoueur2.length && !deplace; x++) {
                    for (int y = 0; y < plateaudujoueur2[x].length && !deplace; y++) {
                        if (plateaudujoueur2[x][y] == 2) {
                            plateaudujoueur2[x][y] = 0;

                            boolean mur = Méthodes.MurZ(plateaudujoueur2, x, y, plateauLabyNouveaux);

                            if (mur == false) {
                                if (plateaudujoueur2[x][y] == 0) {
                                    plateaudujoueur2[x - 1][y] = 2;
                                }
                            } else {
                                System.out.print("impossible mur !!");
                                System.out.println();
                                plateaudujoueur2[x][y] = 2;
                                mur = false;
                            }

                            deplace = true;
                        }
                    }
                }
            }
            if (direction == 's') {
                boolean deplace = false;
                for (int x = 0; x < plateaudujoueur2.length && !deplace; x++) {
                    for (int y = 0; y < plateaudujoueur2[x].length && !deplace; y++) {
                        if (plateaudujoueur2[x][y] == 2) {
                            plateaudujoueur2[x][y] = 0;

                            boolean mur = Méthodes.MurS(plateaudujoueur2, x, y, plateauLabyNouveaux);
                            if (mur == false) {
                                if (plateaudujoueur2[x][y] == 0) {
                                    plateaudujoueur2[x + 1][y] = 2;
                                }
                            } else {
                                System.out.print("impossible mur !!");
                                System.out.println();
                                plateaudujoueur2[x][y] = 2;
                                mur = false;
                            }

                            deplace = true;
                        }
                    }
                }
            }


            if (direction == 't') {
                for (int x = 0; x < plateaudujoueur2.length; x++) {
                    for (int y = 0; y < plateaudujoueur2[x].length; y++) {
                        if (plateaudujoueur2[x][y] == 2) {
                            plateaudujoueur2[x][y] = 5;
                            System.out.println("déplacement terminer !");
                        }
                    }
                }
            }

            bouger = false; // on sort de la boucle
        }
        return plateaudujoueur2;
    }
}

