import java.sql.SQLOutput;
import java.util.Scanner;

public class Méthodes {

    public static void ecranacceuil() {
        System.out.println("=================<<()>>=================");
        System.out.println("|                                      |");
        System.out.println("|        Bienvenue dans le jeu " + "        |");
        System.out.println("|         L A B Y R I N T H E " + "         |");
        System.out.println("|                                      |");
        System.out.println("=================<<()>>=================");
        System.out.println();
    }

    public static void réglesDuJeux() {
        System.out.println("=================<<()>>=================");
        System.out.println("|                                      |");
        System.out.println("|         RÈGLES DU JEU : LABYRINTHE   |");
        System.out.println("|                                      |");
        System.out.println("=================<<()>>=================");


        System.out.println("OBJECTIF DU JEU >>");

        System.out.println("Le but du jeu est de récupérer tous les trésors indiqués");

        System.out.println("DÉROULEMENT Du Jeux >>");

        System.out.println("[1] -> Pousser une tuile dans le labyrinthe :");
        System.out.println("    • Choisissez une rangée fléchée");
        System.out.println("    • Insérez la tuile libre pour modifier les chemins");
        System.out.println("    • La tuile de l'autre côté sort et devient la nouvelle tuile libre");

        System.out.println("[2] -> Déplacer le joueur :");
        System.out.println("    • Déplacez-vous autant de cases que vous voulez");
        System.out.println("    • Vous pouvez faire des virages tant que le chemin est continu");

        System.out.println("[3] -> Récupérer un trésor :");
        System.out.println("    • Si vous atteignez le trésor affiché sur votre carte,");
        System.out.println("      vous le récupérez et révélez la carte suivante.");


        System.out.println("FIN DE LA PARTIE >>");

        System.out.println("Le premier joueur qui a récupéré tous ses trésors");

        System.out.println("============================================");
        System.out.println("|                                          |");
        System.out.println("|           BONNE CHANCE AVENTURIER !      |");
        System.out.println("|                                          |");
        System.out.println("============================================");
    }





    public static int nombreJ() {
        Scanner sc = new Scanner(System.in);
        System.out.println("============================================");
        int nbjoueur;
        do {
            System.out.print("Le nombre de sorcier (2 à 4)? :");
            nbjoueur = sc.nextInt();
            if (nbjoueur != 2) {
                System.out.println("Erreur !! ");
                System.out.println("Entrer 2 pour l'instant !!");
            }
        } while (nbjoueur != 2);
        return nbjoueur;
    }






    public static String[] PseudoJ(int val) {
        Scanner sc = new Scanner(System.in);
        String[] pseudo = new String[val];
        for (int i = 0; i < pseudo.length; i++) {
            System.out.print("Entrez le pseudo n°" + (i + 1) + ":");
            pseudo[i] = sc.nextLine();
        }
        return pseudo;
    }




    public static void AffichageDesJ(String[] pseudo) {
        System.out.println("*)>====<(Voici Les Sorciers)>====<(*");
        for (int i = 0; i < pseudo.length; i++) {
            System.out.println("          >>  " + "[" + pseudo[i] + "]");
        }
    }




    public static void affichageMonde2j(String[][] plateauMapAff , int[][] plateaudujoueur1Aff , char[][] plateaudujchar1Aff , int[][] plateaudujoueur2Aff , char[][] plateaudujchar2Aff ) {
        int taille = 7;



        System.out.print("  ");
        for (int col = 0; col < taille; col++) {
            if (col % 2 == 1) {
                System.out.print("▼  ");
            } else {
                System.out.print("   ");
            }
        }
        System.out.println();


        for (int ligne = 0; ligne < taille; ligne++) {


            if (ligne % 2 == 1) {
                System.out.print("► ");
            } else {
                System.out.print("  ");
            }


            for (int col = 0; col < taille; col++) {
                System.out.printf("%-3s", plateauMapAff[ligne][col]);
            }


            if (ligne % 2 == 1) {
                System.out.print("◄");
            } else {
                System.out.print(" ");
            }


            System.out.print("  █  ");


            for (int col = 0; col < plateaudujoueur1Aff[ligne].length; col++) {
                System.out.printf("%-3c", plateaudujchar1Aff[ligne][col]);
            }


            System.out.print(" █  ");


            for (int col = 0; col < plateaudujoueur2Aff[ligne].length; col++) {
                System.out.printf("%-3c", plateaudujchar2Aff[ligne][col]);
            }

            System.out.println();
        }


        System.out.print("  ");
        for (int col = 0; col < taille; col++) {
            if (col % 2 == 1) {
                System.out.print("▲  ");
            } else {
                System.out.print("   ");
            }
        }
        System.out.println();
    }






    //ça la c'est pour les mur
    public static boolean MurD(int [][] plateaudujoueur , int x, int y , int [][] plateauLabyNouveaux){
        boolean mur = false;

        if(y + 1 >= plateaudujoueur[x].length){
            mur = true;
        }else {

            if (plateauLabyNouveaux[x][y + 1] == 5 || plateauLabyNouveaux[x][y + 1] == 7 || plateauLabyNouveaux[x][y + 1] == 9 || plateauLabyNouveaux[x][y + 1] == 13) {
                mur = true;
            }

            if (plateauLabyNouveaux[x][y + 1] == 5 || plateauLabyNouveaux[x][y] == 8 || plateauLabyNouveaux[x][y] == 10 || plateauLabyNouveaux[x][y] == 14) {
                mur = true;
            }
        }

        return mur;
    }

    public static boolean MurQ(int [][] plateaudujoueur , int x, int y , int [][] plateauLabyNouveaux){
        boolean mur = false;

        if(y - 1 < 0){
            mur = true;

        }else {
            if (plateauLabyNouveaux[x][y - 1] == 5 || plateauLabyNouveaux[x][y - 1] == 8 || plateauLabyNouveaux[x][y - 1] == 10 || plateauLabyNouveaux[x][y - 1] == 14) {
                mur = true;
            }
            if (plateauLabyNouveaux[x][y - 1] == 5 || plateauLabyNouveaux[x][y] == 7 || plateauLabyNouveaux[x][y] == 9 || plateauLabyNouveaux[x][y] == 13) {
                mur = true;
            }
        }


        return mur;
    }

    public static boolean MurZ(int [][] plateaudujoueur , int x, int y , int [][] plateauLabyNouveaux){
        boolean mur = false;

        if(x - 1 < 0){
             mur = true;
        }else {

            if (plateauLabyNouveaux[x - 1][y] == 6 || plateauLabyNouveaux[x - 1][y] == 7 || plateauLabyNouveaux[x - 1][y] == 8 || plateauLabyNouveaux[x - 1][y] == 12) {
                mur = true;
            }

            if (plateauLabyNouveaux[x][y] == 6 || plateauLabyNouveaux[x][y] == 9 || plateauLabyNouveaux[x][y] == 10 || plateauLabyNouveaux[x][y] == 11) {
                mur = true;
            }
        }

        return mur;
    }

    public static boolean MurS(int [][] plateaudujoueur , int x, int y , int [][] plateauLabyNouveaux){
        boolean mur = false;

        if(x + 1 >= plateaudujoueur.length){
            mur = true;
        }else {

            if (plateauLabyNouveaux[x + 1][y] == 6 || plateauLabyNouveaux[x + 1][y] == 9 || plateauLabyNouveaux[x + 1][y] == 10 || plateauLabyNouveaux[x + 1][y] == 11) {
                mur = true;
            }

            if (plateauLabyNouveaux[x][y] == 6 || plateauLabyNouveaux[x][y] == 7 || plateauLabyNouveaux[x][y] == 8 || plateauLabyNouveaux[x][y] == 12) {
                mur = true;
            }
        }

        return mur;
    }




}
