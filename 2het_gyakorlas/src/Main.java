import java.util.Scanner;

public class Main{
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        
        // 1. feladat: Hőmérséklet kategorózálása
        System.out.println("=== 1. FELADAT: HŐMÉRSÉKLET ===");
        System.out.print("Adja meg az aktuális hőmérsékletet (°C): ");
        int homerseklet = scanner.nextInt();

        if (homerseklet < 0) {
            System.out.println("Fagypont alatti");
        } else if (homerseklet < 30) {
            System.out.println("Atlagos");
        } else {
            System.out.println("Tul meleg");
        }
        
        // 2. feladat: Életkor és torta csillagokkal
        System.out.println("\n=== 2. FELADAT: SZÜLETÉSNAPI TORTA ===");
        tortaRajzolas(scanner);
        
        // 3. feladat: Villámtávolság kalkuláció
        System.out.println("\n=== 3. FELADAT: VILLÁMTÁVOLSÁG ===");
        villamnakVillamTavolsag(scanner);
        
        scanner.close();
    }
    
    public static void tortaRajzolas(Scanner scanner) {
        int eletkor = -1;

        while (eletkor < 1 || eletkor > 20) {
            System.out.print("Hany éves vagy? (1-20 között): ");
            eletkor = scanner.nextInt();
            
            if (eletkor < 1 || eletkor > 20) {
                System.out.println("Hibás érték! Kérjük, adjon meg egy számot 1 és 20 között!");
            }
        }
        
        System.out.println();

        for (int i = 0; i < eletkor; i++) {
            System.out.print("*");
        }
        System.out.println();

        for (int i = 0; i < eletkor; i++) {
            System.out.print("|");
        }
        System.out.println();

        for (int i = 0; i < eletkor; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
    
    public static void villamnakVillamTavolsag(Scanner scanner) {
        double masodpercek = -1;

        while (masodpercek < 0) {
            System.out.print("Hány másodperc múlva hallottad a dörgést a villám után?: ");
            masodpercek = scanner.nextDouble();
            
            if (masodpercek < 0) {
                System.out.println("Hibás érték! A másodpercek száma nem lehet negatív!");
            }
        }

        double hangSebesség = 300.0;
        double tavolsag = masodpercek * hangSebesség;

        System.out.println("A villám távolsága: " + tavolsag + " méter");
        System.out.println("A villám távolsága: " + (tavolsag / 1000) + " kilométer");
    }
}