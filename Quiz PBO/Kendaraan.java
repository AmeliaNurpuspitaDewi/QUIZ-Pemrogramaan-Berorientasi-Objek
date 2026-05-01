public class Kendaraan {

    private String idKendaraan;
    private String namaKendaraan;
    private double hargaSewaPerHari;   

    public Kendaraan(String idKendaraan, String namaKendaraan, double hargaSewaPerHari) {
        this.idKendaraan      = idKendaraan;
        this.namaKendaraan    = namaKendaraan;
        this.hargaSewaPerHari = hargaSewaPerHari;
    }

    public Kendaraan(String namaKendaraan, double hargaSewaPerHari) {
        this.idKendaraan      = "KND-" + System.currentTimeMillis();
        this.namaKendaraan    = namaKendaraan;
        this.hargaSewaPerHari = hargaSewaPerHari;
    }

    public String getIdKendaraan()              { return idKendaraan; }
    public void   setIdKendaraan(String id)     { this.idKendaraan = id; }

    public String getNamaKendaraan()            { return namaKendaraan; }
    public void   setNamaKendaraan(String nama) { this.namaKendaraan = nama; }

    public double getHargaSewaPerHari()               { return hargaSewaPerHari; }
    public void   setHargaSewaPerHari(double harga)   { this.hargaSewaPerHari = harga; }


    public double hitungBiayaSewa(int hari) {
        return hargaSewaPerHari * hari;
    }

    public double hitungBiayaSewa(int hari, double diskonPersen) {
        double totalSebelumDiskon = hargaSewaPerHari * hari;
        double potongan           = totalSebelumDiskon * (diskonPersen / 100);
        return totalSebelumDiskon - potongan;
    }

    public void tampilkanInfo() {
        System.out.println("==============================");
        System.out.println("  ID Kendaraan  : " + idKendaraan);
        System.out.println("  Nama          : " + namaKendaraan);
        System.out.printf ("  Harga Sewa    : Rp %,.0f / hari%n", hargaSewaPerHari);
    }
}