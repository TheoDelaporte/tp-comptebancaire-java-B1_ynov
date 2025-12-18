public class CompteCourant extends CompteBancaire {
    private double decouvertMax;

    public CompteCourant(String nom, double solde, double decouvert) {
        super(nom, solde);
        this.decouvertMax = decouvert;
    }

    @Override
    public void retirer(double montant) {
        if (this.solde - montant >= -decouvertMax) {
            this.solde -= montant;
            System.out.println("Retrait OK (CC). Solde : " + this.solde);
        } else {
            System.out.println("Retrait REFUSÉ : Découvert dépassé !");
        }
    }

    @Override
    public void simulationFinMois() {
        double frais = 15.0;
        this.solde -= frais;
        System.out.println("COMPTE COURANT (" + titulaire + ") : Frais de tenue - " + frais + "€");
    }
}