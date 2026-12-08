import java.util.Scanner;

public class Tugas1 {
    
    static int rekursif(int n, int angka) {
        if (n == 0) {
            return 0;
        }

        return angka + rekursif(n - 1, angka + 2);
    }

    static int iteratif(int n, int angka) {
        int total = 0;

        for (int i = 0; i < n; i++) {
            total += angka;
            angka += 2;
        }

        return total;
    }

    static void tampilkanDeret(int n, int angka) {
        for (int i = 0; i < n; i++) {
            System.out.print(angka);

            if (i < n - 1) {
                System.out.print(" + ");
            }

            angka += 2;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n, awal = 1;

        System.out.print("Masukkan N: ");
        n = input.nextInt();


        System.out.println("\nRekursif:");
        tampilkanDeret(n, awal);
        System.out.println(" = " + rekursif(n, awal));

        System.out.println("\nIteratif:");
        tampilkanDeret(n, awal);
        System.out.println(" = " + iteratif(n, awal));

        System.out.println("\nPerbandingan:");

        if (rekursif(n, awal) == iteratif(n, awal)) {
            System.out.println("Hasil kedua fungsi sama.");
        } else {
            System.out.println("Hasil kedua fungsi berbeda.");
        }

        input.close();
    }
}