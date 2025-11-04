/**
 *
 * @author wahyuqaisshadwisampurno
 */
    import java.util.Scanner;

public class BiayaPengiriman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data dari pengguna
        System.out.print("Masukkan berat paket (kg): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan jarak tempuh (km): ");
        double jarak = input.nextDouble();

        System.out.print("Masukkan panjang paket (cm): ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar paket (cm): ");
        double lebar = input.nextDouble();

        System.out.print("Masukkan tinggi paket (cm): ");
        double tinggi = input.nextDouble();

        // Hitung volume
        double volume = panjang * lebar * tinggi;
        double biayaPerKg;

        // Tentukan biaya per kilogram berdasarkan jarak
        if (jarak <= 10) {
            biayaPerKg = 4250;
        } else {
            biayaPerKg = 6000;
        }

        // Hitung total biaya dasar
        double totalBiaya = berat * biayaPerKg;

        // Tambahkan biaya tambahan jika volume > 100 cm^3
        if (volume > 100) {
            totalBiaya += 50000;
        }

        // Tampilkan hasil
        System.out.println("\n=== RINCIAN BIAYA PENGIRIMAN ===");
        System.out.println("Berat Paket      : " + berat + " kg");
        System.out.println("Jarak Tempuh     : " + jarak + " km");
        System.out.println("Volume Paket     : " + volume + " cm³");
        System.out.println("Total Biaya      : Rp " + totalBiaya);

        input.close();
    }
}

