public class Autó {
    private String márka;
    private String modell;
    private int évjárat;
    
    public Autó(String márka, String modell, int évjárat) {
        this.márka = márka;
        this.modell = modell;
        this.évjárat = évjárat;
    }
    
    public void displayInfo() {
        System.out.println("Márka: " + márka);
        System.out.println("Modell: " + modell);
        System.out.println("Évjárat: " + évjárat);
    }
    
    public void startEngine() {
        System.out.println("Az autó indul!");
    }
    
    public void stopEngine() {
        System.out.println("Az autó megáll!");
    }
}
