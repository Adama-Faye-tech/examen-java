package view;

import entity.TypeChambre;
import entity.Reservation;
import service.ReservationService;
import java.util.Scanner;
import java.util.List;

public class MainView {
    private static Scanner scanner = new Scanner(System.in);
    private static ReservationService service = new ReservationService();

    public static void main(String[] args) {
        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");

            switch (choix) {
                case 1: 
                    creerReservation();
                    break;
                case 2:
                    afficherActives();
                    break;
                case 3:
                    annulerReservation();
                    break;
                case 4:
                    afficherCA();
                    break;
                case 5:
                    afficherPlusLongSejour();
                    break;
                case 6:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 6);
    }

    private static void afficherMenu() {
        System.out.println("\nQue souhaitez-vous faire ?");
        System.out.println("1. Créer une nouvelle réservation");
        System.out.println("2. Afficher toutes les réservations actives");
        System.out.println("3. Annuler une réservation");
        System.out.println("4. Calculer le Chiffre d'Affaires prévisionnel");
        System.out.println("5. Afficher la réservation avec le plus long séjour");
        System.out.println("6. Quitter");
    }

    private static void creerReservation() {
        String nom = saisieChaine("Nom du client : ");
        int num = lireEntier("Numero de chambre : ");
        int nuits = lireEntier("Nombre de nuits : ");
        System.out.println("Type : 1.STANDARD 2.CONFORT 3.SUITE");
        int typeChoix = lireEntier("Votre choix : ");
        TypeChambre type = TypeChambre.values()[typeChoix - 1];

        if (service.ajouterReservation(nom, num, nuits, type)) {
            System.out.println("Reservation créée avec succès !");
        } else {
            System.out.println("Erreur : Numéro de chambre ou nombre de nuits invalide.");
        }
    }

    private static void afficherActives() {
        List<Reservation> liste = service.getReservationsActives();
        if (liste.isEmpty()) System.out.println("Aucune réservation active.");
        else liste.forEach(System.out::println);
    }

    private static void annulerReservation() {
        int id = lireEntier("Entrez l'ID à annuler : ");
        try {
            service.annulerReservation(id);
            System.out.println("Reservation annulée.");
        } catch (IllegalArgumentException e) {
            System.out.println("Echec : " + e.getMessage());
        }
    }

    private static void afficherCA() {
        System.out.println("Chiffre d'Affaires prévisionnel : " + service.calculerCA() + " FCFA");
    }

    private static void afficherPlusLongSejour() {
        List<Reservation> liste = service.getReservationsPlusLongSejour();
        if (liste.isEmpty()) System.out.println("Aucune réservation active.");
        else {
            System.out.println("Reservation(s) avec le plus long séjour :");
            liste.forEach(System.out::println);
        }
    }

    private static String saisieChaine(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }

    private static int lireEntier(String msg) {
        System.out.print(msg);
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }
}
