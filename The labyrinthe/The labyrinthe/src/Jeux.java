import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Jeux {

    public static void labyrinthe(){

        //initialisation du nombre de sorcier(joueur) !
        int nbsorcier = Méthodes.nombreJ();
        System.out.println("Voici le nombre de joueur ! " + " " +nbsorcier);

        //initialisation des noms des sorciers(joueur) !
        String [] pseudo = Méthodes.PseudoJ(nbsorcier);

        //affichage des pseudo (joueur) !
        Méthodes.AffichageDesJ(pseudo);
        System.out.println();
        System.out.println("*)>=====<( <COMMENCER!!> )>=====<(*");
        System.out.println();

        List<Integer> tresorsJ1 = new ArrayList<>();
        tresorsJ1.add(15);
        tresorsJ1.add(16);
        tresorsJ1.add(17);
        tresorsJ1.add(18);

        List<Integer> tresorsJ2 = new ArrayList<>();
        tresorsJ2.add(19);
        tresorsJ2.add(20);
        tresorsJ2.add(21);
        tresorsJ2.add(22);

        int scoreJ1 = 0;
        int scoreJ2 = 0;

        Tresor.afficherTresors(pseudo[0], tresorsJ1);
        Tresor.afficherTresors(pseudo[1], tresorsJ2);
        System.out.println();


        if (nbsorcier == 2){

            int [][] plateauLaby = Laby.plateau();
            String [][] plateauLabychar = Tuile.plateauLabyConvertion(plateauLaby);

            int [][] plateaudujoueur1 = PlateauJoueur.plateauJoueur1(plateauLaby);
            char [][] plateaudujchar1 = PlateauJoueur.plateauConvertion(plateaudujoueur1);

            int [][] plateaudujoueur2 = PlateauJoueur.plateauJoueur2(plateauLaby);
            char [][] plateaudujchar2 = PlateauJoueur.plateauConvertion(plateaudujoueur2);

            int [][] plateauT1 = PlateauJoueur.plateauTresor1(plateaudujoueur1);
            int [][] plateauT2 = PlateauJoueur.plateauTresor2(plateaudujoueur2);



            Méthodes.affichageMonde2j(
                    plateauLabychar,
                    plateaudujoueur1 ,plateaudujchar1,
                    plateaudujoueur2 , plateaudujchar2
            );

            boolean deplace = true;
            int tour = 1;
            int fin = 0;
            Random rd = new Random();
            int[] TuileDisponible = {0};

            while (deplace) {

                System.out.println("C'est à " + pseudo[0] + "  de jouer");

                if(tour == 1){
                    int tuileBrute = rd.nextInt(14 - 5 + 1) + 5;
                    TuileDisponible[0] = Tuile.tuileDisponible(tuileBrute);
                    System.out.println("Tuile disponible : " + Tuile.tuileStringConvertion(TuileDisponible[0]));
                }

                if(tour > 1){
                    TuileDisponible[0] = Tuile.tuileDisponible(TuileDisponible[0]);
                    System.out.println("Tuile disponible : " + Tuile.tuileStringConvertion(TuileDisponible[0]));
                }

                int[][] plateauLabyNouveaux = Déplacement.plateau(plateauLaby , TuileDisponible);
                String [][] plateauLabycharNouveaux = Tuile.plateauLabyConvertion(plateauLabyNouveaux);

                int[][] plateaudujoueur1Nouveaux = Déplacement.decalageJoueur(plateaudujoueur1, Déplacement.dernierX, Déplacement.dernierY);
                char [][] plateaudujchar1Nouveaux = PlateauJoueur.plateauConvertion(plateaudujoueur1Nouveaux);

                int[][] plateaudujoueur2Nouveaux = Déplacement.decalageJoueur(plateaudujoueur2, Déplacement.dernierX, Déplacement.dernierY);
                char [][] plateaudujchar2Nouveaux = PlateauJoueur.plateauConvertion(plateaudujoueur2Nouveaux);

                plateauT1 = Déplacement.decalageJoueur(plateauT1, Déplacement.dernierX, Déplacement.dernierY);
                plateauT2 = Déplacement.decalageJoueur(plateauT2, Déplacement.dernierX, Déplacement.dernierY);

                Méthodes.affichageMonde2j(
                        plateauLabycharNouveaux ,
                        plateaudujoueur1Nouveaux ,plateaudujchar1Nouveaux ,
                        plateaudujoueur2Nouveaux , plateaudujchar2Nouveaux
                );


                while(fin < 1){
                    plateaudujoueur1Nouveaux = Déplacement.plateauJoueur1(plateaudujoueur1 , plateauLabyNouveaux);
                    plateaudujchar1Nouveaux = PlateauJoueur.plateauConvertion(plateaudujoueur1Nouveaux);

                    plateaudujoueur2Nouveaux = Enregistrement.plateauJoueurSauvG(plateaudujoueur2);
                    plateaudujchar2Nouveaux = PlateauJoueur.plateauConvertion(plateaudujoueur2Nouveaux);

                    Méthodes.affichageMonde2j(
                            plateauLabycharNouveaux ,
                            plateaudujoueur1Nouveaux ,plateaudujchar1Nouveaux ,
                            plateaudujoueur2Nouveaux , plateaudujchar2Nouveaux
                    );

                    for (int x = 0; x < plateaudujoueur1Nouveaux.length ; x++) {
                        for (int y = 0; y < plateaudujoueur1Nouveaux[x].length ; y++) {

                            if(plateaudujoueur1Nouveaux[x][y] == 5 || plateaudujoueur1Nouveaux[x][y] == 1){

                                int tresorPresent = plateauT1[x][y];

                                if (tresorsJ1.contains(tresorPresent)) {
                                    scoreJ1++;
                                    tresorsJ1.remove(Integer.valueOf(tresorPresent));
                                    System.out.println(" " + pseudo[0] + " à trouvé le trésor " + tresorPresent + " ! Score = " + scoreJ1);
                                }
                                if(plateaudujoueur1Nouveaux[x][y] == 5){
                                    plateaudujoueur1Nouveaux[x][y] = 1;
                                    fin = 2;
                                    tour++;
                                }
                            }
                        }
                    }
                }
                if(scoreJ2 == 4 || scoreJ1 == 4) {
                    deplace = false;
                    break;
                }

                System.out.println("C'est à " + pseudo[1] + "  de jouer");

                System.out.println();

                TuileDisponible[0] = Tuile.tuileDisponible(TuileDisponible[0]);
                System.out.println("Tuile disponible : " + Tuile.tuileStringConvertion(TuileDisponible[0]));

                plateauLabyNouveaux = Déplacement.plateau(plateauLaby , TuileDisponible);
                plateauLabycharNouveaux = Tuile.plateauLabyConvertion(plateauLabyNouveaux);

                plateaudujoueur1Nouveaux = Déplacement.decalageJoueur(plateaudujoueur1, Déplacement.dernierX, Déplacement.dernierY);
                plateaudujchar1Nouveaux = PlateauJoueur.plateauConvertion(plateaudujoueur1Nouveaux);

                plateaudujoueur2Nouveaux = Déplacement.decalageJoueur(plateaudujoueur2, Déplacement.dernierX, Déplacement.dernierY);
                plateaudujchar2Nouveaux = PlateauJoueur.plateauConvertion(plateaudujoueur2Nouveaux);

                plateauT1 = Déplacement.decalageJoueur(plateauT1, Déplacement.dernierX, Déplacement.dernierY);
                plateauT2 = Déplacement.decalageJoueur(plateauT2, Déplacement.dernierX, Déplacement.dernierY);

                Méthodes.affichageMonde2j(
                        plateauLabycharNouveaux ,
                        plateaudujoueur1Nouveaux ,plateaudujchar1Nouveaux ,
                        plateaudujoueur2Nouveaux , plateaudujchar2Nouveaux
                );


                while(fin > 1){
                    plateaudujoueur1Nouveaux = Enregistrement.plateauJoueurSauvG(plateaudujoueur1);
                    plateaudujchar1Nouveaux = PlateauJoueur.plateauConvertion(plateaudujoueur1Nouveaux);

                    plateaudujoueur2Nouveaux = Déplacement.plateauJoueur2(plateaudujoueur2 , plateauLabyNouveaux);
                    plateaudujchar2Nouveaux = PlateauJoueur.plateauConvertion(plateaudujoueur2Nouveaux);

                    Méthodes.affichageMonde2j(
                            plateauLabycharNouveaux ,
                            plateaudujoueur1Nouveaux ,plateaudujchar1Nouveaux ,
                            plateaudujoueur2Nouveaux , plateaudujchar2Nouveaux
                    );

                    for (int x = 0; x < plateaudujoueur2Nouveaux.length ; x++) {
                        for (int y = 0; y < plateaudujoueur2Nouveaux[x].length ; y++) {

                            if(plateaudujoueur2Nouveaux[x][y] == 5 || plateaudujoueur2Nouveaux[x][y] == 2){

                                int tresorPresent = plateauT2[x][y];

                                if (tresorsJ2.contains(tresorPresent)) {
                                    scoreJ2++;
                                    tresorsJ2.remove(Integer.valueOf(tresorPresent));
                                    System.out.println(" " + pseudo[1] + " à trouvé le trésor " + tresorPresent + " ! Score = " + scoreJ2);
                                }
                                if(plateaudujoueur2Nouveaux[x][y] == 5){
                                    plateaudujoueur2Nouveaux[x][y] = 2;
                                    fin = 0;
                                    tour++;
                                }
                            }
                        }
                    }
                }
                if(scoreJ2 == 4 || scoreJ1 == 4) {
                    deplace = false;
                    break;
                }
            }

            System.out.println();


            System.out.println("=== FIN DU JEU ===");
            System.out.println(pseudo[0] + " Score: " + scoreJ1);
            System.out.println(pseudo[1] + " Score: " + scoreJ2);

            if(scoreJ1 > scoreJ2){
                System.out.println("🎉 " + pseudo[0] + " a gagné !");
            } else if(scoreJ2 > scoreJ1){
                System.out.println("🎉 " + pseudo[1] + " a gagné !");
            } else {
                System.out.println("🤝 Match nul !");
            }

            //sous menu apres game !

            Ongler.SousMenu();
        }
    }
}
