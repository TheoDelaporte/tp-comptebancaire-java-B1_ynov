public class CompteCourant extends CompteBancaire {
    
    private double decouvertAutorise;

    public CompteCourant(String titulaire, double soldeInitial, double decouvert) {
        super(titulaire, soldeInitial);

        this.decouvertAutorise = decouvert;
    }

    @Override
    public void retirer(double montant) {
        if (this.solde - montant >= -decouvertAutorise) {
            this.solde -= montant;
            System.out.println(titulaire + " retire " + montant + " € (Solde : " + solde + " / Découvert max : -" + decouvertAutorise + ")");
        } else {
            System.out.println("ERREUR : Plafond de découvert dépassé pour " + titulaire);
        }
    }
}