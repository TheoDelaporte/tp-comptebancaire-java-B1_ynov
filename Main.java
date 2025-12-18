import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CompteCourant cc = new CompteCourant("Elon", 500, 1000);
        LivretA la = new LivretA("Jean", 3000);

        boolean continuer = true;

        System.out.println("Bienvenue à la Banque Java !");

        while (continuer) {
            System.out.println("\n-----------------------------------");
            System.out.println("  ETAT ACTUEL :");

            System.out.println("  [CC] Elon : " + cc.getSolde() + " EUR");
            System.out.println("  [LA] Jean : " + la.getSolde() + " EUR");
            System.out.println("-----------------------------------");
            
            System.out.println("QUE VOULEZ-VOUS FAIRE ?");
            System.out.println("1. Déposer sur le Compte Courant");
            System.out.println("2. Retirer sur le Compte Courant (Découvert possible)");
            System.out.println("3. Déposer sur le Livret A");
            System.out.println("4. Retirer sur le Livret A (Pas de découvert)");
            System.out.println("5. Simuler fin d'année (Verser les intérêts Livret A)");
            System.out.println("6. Quitter");
            System.out.print("> Votre choix : ");

            int choix = scanner.nextInt();

            double montant = 0;

            switch (choix) {
                case 1:
                    System.out.print("Montant à déposer : ");
                    montant = scanner.nextDouble();
                    cc.deposer(montant);
                    break;

                case 2:
                    System.out.print("Montant à retirer : ");
                    montant = scanner.nextDouble();
                    cc.retirer(montant); 
                    break;

                case 3:
                    System.out.print("Montant à déposer : ");
                    montant = scanner.nextDouble();
                    la.deposer(montant);
                    break;

                case 4:
                    System.out.print("Montant à retirer : ");
                    montant = scanner.nextDouble();
                    la.retirer(montant); 
                    break;

                case 5:
                    la.appliquerInterets();
                    break;

                case 6:
                    System.out.println("Fermeture du guichet. Au revoir !");
                    continuer = false;
                    break;

                default:
                    System.out.println("Choix invalide, réessayez.");
            }
        }
        
        scanner.close();
    }
}