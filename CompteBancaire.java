public abstract class CompteBancaire {
    protected String titulaire;
    protected double solde;

    public CompteBancaire(String titulaire, double solde) {
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public void deposer(double montant) {
        this.solde += montant;
        System.out.println("Dépôt de " + montant + "€ sur le compte de " + titulaire);
    }

    public void retirer(double montant) {
        if (this.solde >= montant) {
            this.solde -= montant;
            System.out.println("Retrait effectué. Nouveau solde : " + this.solde);
        } else {
            System.out.println("Fonds insuffisants !");
        }
    }

    public abstract void simulationFinMois();

    public String toString() {
        return "Titulaire : " + titulaire + " | Solde : " + solde + " €";
    }
}