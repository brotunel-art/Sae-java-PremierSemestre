import java.util.Scanner;

public class Ongler {
    public static void SousMenu(){
        Scanner scanner = new Scanner(System.in);
        int choix = 0;
        while(true){
            System.out.println("============<(Fin de Partie)>=============");
            System.out.println("|                                        |");
            System.out.println("| 1 - Revenir au menu => [choix1] !"+"      |");
            System.out.println("| 2 - Rejouer => [choix2] !" + "              |");
            System.out.println("| 3 - Quitter => [choix3] !" + "              |");
            System.out.println("|                                        |");
            System.out.println("==========================================");
            System.out.println();
            System.out.println("choisissez parmis c'est choix (1 à 3)!!");
            System.out.print("choix numero :");

            choix = scanner.nextInt();

            switch (choix){

                //Revenir au menu !
                case 1:
                    Menu.menuJeux();
                    break;

                //Recommencer la partie du jeux !
                case 2:
                    Jeux.labyrinthe();
                    Ongler.SousMenu();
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
