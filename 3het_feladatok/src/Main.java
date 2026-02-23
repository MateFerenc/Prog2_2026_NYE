class Diák {
    private String név;
    private double[] osztályzatok;
    
    public Diák(String név, double[] osztályzatok) {
        this.név = név;
        this.osztályzatok = osztályzatok;
    }
    
    public double calculateAverage() {
        if (osztályzatok == null || osztályzatok.length == 0) {
            return 0.0;
        }
        
        double sum = 0;
        for (double osztályzat : osztályzatok) {
            sum += osztályzat;
        }
        
        return sum / osztályzatok.length;
    }
    
    public String getNév() {
        return név;
    }
    
    public double[] getOsztályzatok() {
        return osztályzatok;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Autó osztály tesztelése ===");
        Autó autó = new Autó("Toyota", "Corolla", 2022);
        autó.displayInfo();
        autó.startEngine();
        autó.stopEngine();
        
        System.out.println("\n=== Diák osztály tesztelése ===");
        double[] osztályzatok = {4.5, 5.0, 4.0, 3.5, 5.0};
        Diák diák = new Diák("Nagy János", osztályzatok);
        System.out.println("Diák neve: " + diák.getNév());
        System.out.println("Osztályzatok: ");
        for (double jegy : diák.getOsztályzatok()) {
            System.out.print(jegy + " ");
        }
        System.out.println("\nÁtlagos osztályzat: " + diák.calculateAverage());
    }
}
