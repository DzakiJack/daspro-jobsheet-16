import java.util.Scanner;

public class Tugas2 {

    static double diskon(double harga, int tahap, int jumlah) {

        if (tahap > jumlah) {
            return harga;
        }

        harga = harga * 0.90;

        System.out.println("Harga setelah diskon tahap " + tahap + ": Rp" + harga);

        return diskon(harga, tahap + 1, jumlah);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double hargaAwal, hargaAkhir;
        int jumlahTahap;

        System.out.print("Masukkan harga awal: ");
        hargaAwal = input.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        jumlahTahap = input.nextInt();

        if (hargaAwal < 0 || jumlahTahap < 0) {
            System.out.println("Input tidak valid!");
            return;
        }

        System.out.println();

        hargaAkhir = diskon(hargaAwal, 1, jumlahTahap);

        System.out.println("\nHarga akhir: Rp" + hargaAkhir);

        input.close();
    }
}