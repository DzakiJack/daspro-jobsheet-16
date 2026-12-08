import java.util.Scanner;

public class Percobaan3 {
    static double hitungLaba(double saldo, int tahun, double persentase) {
    if (tahun == 0) {
        return saldo;
    } else {
        return (1 + persentase) *
                hitungLaba(saldo, tahun - 1, persentase);
    }
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun): ");
        tahun = sc.nextInt();
        System.out.print("Jumlah saldo setelah " + tahun + " tahun : ");
        System.out.print(hitungLaba(saldoAwal, tahun, 0.1));
    
        sc.close();
    }
}
