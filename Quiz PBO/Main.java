public class Main {

    public static void main(String[] args) {

        Mobil mobil1 = new Mobil("M-001", "Toyota Avanza", 350_000, 4);

        Mobil mobil2 = new Mobil("Honda Jazz", 400_000, 2);

        Motor motor1 = new Motor("MT-001", "Honda Vario 125", 120_000, "Matic");

        Motor motor2 = new Motor("Yamaha RX King", 100_000, "Manual");

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║   INFO KENDARAAN TERSEDIA    ║");
        System.out.println("╚══════════════════════════════╝");

        mobil1.tampilkanInfo();
        mobil2.tampilkanInfo();
        motor1.tampilkanInfo();
        motor2.tampilkanInfo();

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║   SIMULASI PENYEWAAN         ║");
        System.out.println("╚══════════════════════════════╝");

        int hariSewa = 5;

        double biayaMobil1 = mobil1.hitungBiayaSewa(hariSewa);
        System.out.println("\n[Sewa] " + mobil1.getNamaKendaraan());
        System.out.println("  Durasi         : " + hariSewa + " hari");
        System.out.printf ("  Total Biaya    : Rp %,.0f%n", biayaMobil1);

        double diskonMobil2 = 15;
        double biayaMobil2  = mobil2.hitungBiayaSewa(hariSewa, diskonMobil2);
        System.out.println("\n[Sewa] " + mobil2.getNamaKendaraan());
        System.out.println("  Durasi         : " + hariSewa + " hari");
        System.out.println("  Diskon         : " + (int)diskonMobil2 + "%");
        System.out.printf ("  Total Biaya    : Rp %,.0f%n", biayaMobil2);

        double biayaMotor1 = motor1.hitungBiayaSewa(3);
        System.out.println("\n[Sewa] " + motor1.getNamaKendaraan());
        System.out.println("  Durasi         : 3 hari");
        System.out.printf ("  Total Biaya    : Rp %,.0f%n", biayaMotor1);

        double biayaMotor2 = motor2.hitungBiayaSewa(7, 10);
        System.out.println("\n[Sewa] " + motor2.getNamaKendaraan());
        System.out.println("  Durasi         : 7 hari");
        System.out.println("  Diskon         : 10%");
        System.out.printf ("  Total Biaya    : Rp %,.0f%n", biayaMotor2);

        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║   UPDATE DATA (Setter)       ║");
        System.out.println("╚══════════════════════════════╝");

        System.out.println("\nHarga lama " + mobil1.getNamaKendaraan()
                           + " : Rp " + String.format("%,.0f", mobil1.getHargaSewaPerHari()));

        mobil1.setHargaSewaPerHari(375_000); 

        System.out.println("Harga baru " + mobil1.getNamaKendaraan()
                           + " : Rp " + String.format("%,.0f", mobil1.getHargaSewaPerHari()));

        System.out.println("\nProgram selesai. Terima kasih!");
    }
}