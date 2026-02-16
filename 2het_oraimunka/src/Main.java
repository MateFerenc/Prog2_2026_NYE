import java.util.Scanner;

public class Main {
    public static void main(String [] args) {

        int szam = 0xff;
        System.out.println("A Szám értékke:" + szam);

        float pi = 3.1415F;
        System.out.println("Pi =" + pi);
        double pi2 = 3.1415;
        System.out.println("Pi2 = " + pi2);
        double tort = 45.7e3;
        System.out.println("Tört = " + tort);
        char karakterek = '\u2713';
        System.out.println("Karakterek = " + karakterek);
        String szoveg = "barackpálinka";
        System.out.println("Szöveg: " + szoveg.substring(0, 6));
        boolean flag = true;
        if (flag) {
            System.out.println("Iagz a flag értéke");
        }

        Scanner input = new Scanner(System.in);
        System.out.print("Adj meg egy számot: ");
        //szam = input.nextInt();
        szam = Integer.parseInt(input.nextLine()) ;
        System.out.println("A kapott szám: " + szam);
        //input.nextLine();
        System.out.println("Adj meg egy szöveget: ");
        szoveg = input.nextLine();
        System.out.println("A kapott szöveg: " + szoveg);
    }

}
