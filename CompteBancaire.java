public class CompteBancaire {
    protected String titulaire;
    protected double solde;

    public CompteBancaire(String titulaire, double soldeInitial) {
        this.titulaire = titulaire;
        this.solde = soldeInitial;
    }

    public void deposer(double montant) {
        if (montant > 0) {
            this.solde += montant;
            System.out.println(titulaire + " dépose " + montant + " €. (Nouveau solde : " + this.solde + ")");
        }
    }

    public void retirer(double montant) {
        if (this.solde >= montant) {
            this.solde -= montant;
            System.out.println(titulaire + " retire " + montant + " €. (Nouveau solde : " + this.solde + ")");
        } else {
            System.out.println("ERREUR pour " + titulaire + " : Solde insuffisant (" + this.solde + " €)");
        }
    }

    public double getSolde() {
        return this.solde;
    }
    
    public String getTitulaire() {
        return this.titulaire;
    }
    
    public void afficherInfo() {
        System.out.println("Compte de " + titulaire + " | Solde : " + solde + " €");
    }
}