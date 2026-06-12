import java.util.Scanner;

public class Menu {

    public static void menuJeux(){
        Scanner scanner = new Scanner(System.in);
        int choix = 0;
        while(true){
            System.out.println("=================<[MENU]>=================");
            System.out.println("|                                        |");
            System.out.println("| 1 - Les regles du jeux => [choix1] !"+"   |");
            System.out.println("| 2 - JOUER => [choix2] !" + "                |");
            System.out.println("| 3 - Quitter => [choix3] !" + "              |");
            System.out.println("|                                        |");
            System.out.println("==========================================");
            System.out.println();
            System.out.println("choisissez parmis c'est choix (1 à 3)!!");
            System.out.print("choix numero :");
            choix = scanner.nextInt();

            switch (choix){

                //Les regles du jeux !
                case 1:
                    Méthodes.réglesDuJeux();
                    break;

                //Commencer la partie de jeux !
                case 2:
                    Jeux.labyrinthe();
                    break;

                //Quitter le programme !
                case 3:
                    System.exit(0);
                    break;

            }
            if(choix == 2){
                break;
            }
        }
    }


}
