public class LivretA extends CompteBancaire {
    
    private double tauxInteret;

    public LivretA(String titulaire, double soldeInitial) {
        super(titulaire, soldeInitial);
        this.tauxInteret = 0.02;
    }

    public void appliquerInterets() {
        double gain = this.solde * this.tauxInteret;
        this.solde += gain;
        System.out.println("Intérêts versés sur le Livret A de " + titulaire + " : +" + gain + " €");
    }
}