import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ArrayList<CompteBancaire> agence = new ArrayList<>();

        agence.add(new CompteCourant("Elon", 500, 1000));
        agence.add(new LivretA("Jean", 3000));
        agence.add(new CompteCourant("Isabelle", 200, 0));

        boolean continuer = true;

        while (continuer) {
            System.out.println("\n=== GESTION AGENCE BANCAIRE ===");
            System.out.println("1. Lister les comptes");
            System.out.println("2. Ajouter un nouveau compte");
            System.out.println("3. Faire une opération (Dépôt/Retrait)");
            System.out.println("4. Simulation fin de mois (Polymorphisme)");
            System.out.println("5. Quitter");
            System.out.print("> Votre choix : ");

            int choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    System.out.println("--- LISTE DES CLIENTS ---");
                    for (int i = 0; i < agence.size(); i++) {
                        System.out.println("[" + i + "] " + agence.get(i).toString());
                    }
                    break;

                case 2:
                    System.out.println("Type de compte ? (1: Courant, 2: Livret A)");
                    int type = scanner.nextInt();
                    System.out.print("Nom du client : ");
                    String nom = scanner.next();
                    System.out.print("Solde de départ : ");
                    double solde = scanner.nextDouble();

                    if (type == 1) {
                        agence.add(new CompteCourant(nom, solde, 500));
                    } else {
                        agence.add(new LivretA(nom, solde));
                    }
                    System.out.println("Compte créé avec succès !");
                    break;

                case 3:
                    System.out.print("Numéro du compte (voir liste) : ");
                    int index = scanner.nextInt();

                    if (index >= 0 && index < agence.size()) {
                        CompteBancaire compteSelectionne = agence.get(index);
                        
                        System.out.println("Vous êtes sur le compte de " + compteSelectionne.toString());
                        System.out.println("1. Déposer | 2. Retirer");
                        int action = scanner.nextInt();
                        System.out.print("Montant : ");
                        double montant = scanner.nextDouble();

                        if (action == 1) {
                            compteSelectionne.deposer(montant);
                        } else {
                            compteSelectionne.retirer(montant);
                        }
                    } else {
                        System.out.println("ERREUR : Ce compte n'existe pas.");
                    }
                    break;

                case 4:
                    System.out.println("--- TRAITEMENT FIN DE MOIS ---");
                    for (CompteBancaire c : agence) {
                        c.simulationFinMois(); 
                    }
                    break;

                case 5:
                    continuer = false;
                    break;
            }
        }
        scanner.close();
        System.out.println("Fermeture de l'agence.");
    }
}