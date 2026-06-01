import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//-------------------------------ESERCIZIO 1-----------------------------------------
        int x = 10;
        int y = 2;
        int risultato = x * y;
        System.out.println(risultato);

//-------------------------------ESERCIZIO 2-----------------------------------------
        String frase = "Il risultato è: " + risultato;
        System.out.println(frase);

//-------------------------------ESERCIZIO 3-----------------------------------------
        String[] array = {"uno", "due", "tre", "quattro", "cinque"};
        String[] nuovoArray = inserisco(array, "NUOVA");

        System.out.println("Lunghezza array: " + array.length);
        System.out.println(Arrays.toString(array));
        System.out.println(Arrays.toString(nuovoArray));

//-------------------------------ESERCIZIO 4------------------------------------------
        Scanner input = new Scanner(System.in);

        System.out.println("Inserisci prima stringa:");
        String p1 = input.nextLine();

        System.out.println("Inserisci seconda stringa:");
        String p2 = input.nextLine();

        System.out.println("Inserisci terza stringa:");
        String p3 = input.nextLine();

        System.out.println("Ordinto:" + (p1 + " " + p2 + " " + p3));
        System.out.println("Invertito:" + (p3 + " " + p2 + " " + p1));

//-------------------------------ESERCIZIO 5--------------------------------------------

        System.out.println("Perimetro rettangolo: " + perimetroRettangolo(5.0, 3.0));

        System.out.println("Pari o dispari di 7: " + pariDispari(7));

        System.out.println("Area: " + areaTriangolo(3, 4, 5));
    }

//----------------------------------ARRAY------------------------------------------------

    public static String[] inserisco(String[] array, String parola) {

        String[] nuovoArray = new String[6];

        nuovoArray[0] = array[0];
        nuovoArray[1] = array[1];
        nuovoArray[2] = parola;
        nuovoArray[3] = array[2];
        nuovoArray[4] = array[3];
        nuovoArray[5] = array[4];

        return nuovoArray;
    }

//-------------------------------METODI-----------------------------------------

    public static double perimetroRettangolo(double a, double b) {
        return 2 * (a + b);
    }

    public static int pariDispari(int n) {
        if (n % 2 == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static double areaTriangolo(double a, double b, double c) {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}