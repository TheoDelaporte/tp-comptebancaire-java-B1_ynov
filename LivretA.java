public class LivretA extends CompteBancaire {
    
    public LivretA(String nom, double solde) { super(nom, solde); }

    @Override
    public void simulationFinMois() {
        double interets = this.solde * 0.02;
        this.solde += interets;
        System.out.println("LIVRET A (" + titulaire + ") : Intérêts générés + " + interets + "€");
    }
}