import java.util.Random;
import java.util.Scanner;

public class Tuile {

    public static int[][] placementTuile(int[][] plateau) {
        Random rd = new Random();
        // placement des tuiles [5 à 14] !
        plateau [0][0] = 9;
        plateau [0][6] = 10;
        plateau [6][0] = 7;
        plateau [6][6] = 8;
        int nbtuiles = 0;
        while (nbtuiles < 45) {
            //On determine leur coordonné(x/y) au hasard !
            int x = rd.nextInt(7);
            int y = rd.nextInt(7);

            if (plateau[x][y] == 0) {    //donc si la case est libre !
                plateau[x][y] = rd.nextInt(14 - 5 + 1) + 5;   //Alors mettre une tuile entre [5 et 14] !
                nbtuiles++;
            }
        }
        return plateau;
    }

    public static String[][] plateauLabyConvertion(int[][] plateauLaby) {

        String [][] plateaulaby = new String[plateauLaby.length][plateauLaby[0].length];

        for (int x = 0; x < plateauLaby.length; x++) {
            for (int y = 0; y < plateauLaby[x].length; y++) {
                if(plateauLaby[x][y] == 5){
                    plateaulaby[x][y] = "│";
                }else if(plateauLaby[x][y] == 6){
                    plateaulaby[x][y] = "──";
                }else if(plateauLaby[x][y] == 7){
                    plateaulaby[x][y] = "└";
                }else if(plateauLaby[x][y] == 8){
                    plateaulaby[x][y] = "┘";
                }else if(plateauLaby[x][y] == 9){
                    plateaulaby[x][y] = "┌";
                }else if(plateauLaby[x][y] == 10){
                    plateaulaby[x][y] = "┐";
                }else if(plateauLaby[x][y] == 11){
                    plateaulaby[x][y] = "┬";
                }else if(plateauLaby[x][y] == 12){
                    plateaulaby[x][y] = "┴";
                }else if(plateauLaby[x][y] == 13){
                    plateaulaby[x][y] = "├";
                }else if(plateauLaby[x][y] == 14){
                    plateaulaby[x][y] = "┤";
                }
            }
        }
        return plateaulaby;
    }

    public static String tuileStringConvertion(int tuileDisponibleDébutnb){
        String tuileDisponibleDébut = "rien";
        if(tuileDisponibleDébutnb == 5){
            tuileDisponibleDébut = "│";
        }else if(tuileDisponibleDébutnb == 6){
            tuileDisponibleDébut = "──";
        }else if(tuileDisponibleDébutnb == 7){
            tuileDisponibleDébut = "└";
        }else if(tuileDisponibleDébutnb == 8){
            tuileDisponibleDébut = "┘";
        }else if(tuileDisponibleDébutnb == 9){
            tuileDisponibleDébut = "┌";
        }else if(tuileDisponibleDébutnb == 10){
            tuileDisponibleDébut = "┐";
        }else if(tuileDisponibleDébutnb == 11){
            tuileDisponibleDébut = "┬";
        }else if(tuileDisponibleDébutnb == 12){
            tuileDisponibleDébut = "┴";
        }else if(tuileDisponibleDébutnb == 13){
            tuileDisponibleDébut = "├";
        }else if(tuileDisponibleDébutnb == 14){
            tuileDisponibleDébut = "┤";
        }
        return tuileDisponibleDébut;
    }



    public static int tuileDisponible(int tuiledisponible) {
        Scanner sc = new Scanner(System.in);
        int choix;
        //tuile de 5 à 6
        if(tuiledisponible == 5 || tuiledisponible == 6){
            int tuileSens1 = 5;
            String tuilesSens1Convertis = Tuile.tuileStringConvertion(tuileSens1);
            int tuileSens2 = 6;
            String tuilesSens2Convertis = Tuile.tuileStringConvertion(tuileSens2);
            do{
                System.out.print("Choisie le sens [entre nb 1 ou 2]" + "[" + tuilesSens1Convertis + "   " + tuilesSens2Convertis + "]");
                choix = sc.nextInt();
                if(choix == 1){
                    tuiledisponible = 5;
                }else if(choix == 2){
                    tuiledisponible = 6;
                }
            }while (choix < 1 || choix > 2);
        }
        //tuile de 7 à 10
        if(tuiledisponible == 7 || tuiledisponible == 8 ||  tuiledisponible == 9 ||  tuiledisponible == 10){
            int tuileSens1 = 7;
            String tuilesSens1Convertis = Tuile.tuileStringConvertion(tuileSens1);
            int tuileSens2 = 8;
            String tuilesSens2Convertis = Tuile.tuileStringConvertion(tuileSens2);
            int tuileSens3 = 9;
            String tuilesSens3Convertis = Tuile.tuileStringConvertion(tuileSens3);
            int tuileSens4 = 10;
            String tuilesSens4Convertis = Tuile.tuileStringConvertion(tuileSens4);

            do{
                System.out.print("Choisie le sens [entre nb 1 à 4]" + "[" + tuilesSens1Convertis + "   " + tuilesSens2Convertis + "   " + tuilesSens3Convertis + "   " + tuilesSens4Convertis +"]");
                choix = sc.nextInt();
                if(choix == 1){
                    tuiledisponible = 7;
                }else if(choix == 2){
                    tuiledisponible = 8;
                }else if(choix == 3){
                    tuiledisponible = 9;
                }else if(choix == 4){
                    tuiledisponible = 10;
                }
            }while (choix < 1 || choix > 4);
        }
        //tuile de 11 à 14
        if(tuiledisponible == 11 || tuiledisponible == 12 ||  tuiledisponible == 13 ||  tuiledisponible == 14){
            int tuileSens1 = 11;
            String tuilesSens1Convertis = Tuile.tuileStringConvertion(tuileSens1);
            int tuileSens2 = 12;
            String tuilesSens2Convertis = Tuile.tuileStringConvertion(tuileSens2);
            int tuileSens3 = 13;
            String tuilesSens3Convertis = Tuile.tuileStringConvertion(tuileSens3);
            int tuileSens4 = 14;
            String tuilesSens4Convertis = Tuile.tuileStringConvertion(tuileSens4);

            do{
                System.out.print("Choisie le sens [entre nb 1 à 4]" + "[" + tuilesSens1Convertis + "   " + tuilesSens2Convertis + "   " + tuilesSens3Convertis + "   " + tuilesSens4Convertis +"]");
                choix = sc.nextInt();
                if(choix == 1){
                    tuiledisponible = 11;
                }else if(choix == 2){
                    tuiledisponible = 12;
                }else if(choix == 3){
                    tuiledisponible = 13;
                }else if(choix == 4){
                    tuiledisponible = 14;
                }
            }while (choix < 1 || choix > 4);
        }

        return tuiledisponible;
    }

}
