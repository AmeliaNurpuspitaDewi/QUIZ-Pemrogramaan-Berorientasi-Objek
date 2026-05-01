public class Mobil extends Kendaraan {

    private int jumlahPintu;

    public Mobil(String idKendaraan, String namaKendaraan,
                 double hargaSewaPerHari, int jumlahPintu) {
        super(idKendaraan, namaKendaraan, hargaSewaPerHari);  // panggil constructor parent
        this.jumlahPintu = jumlahPintu;
    }

    public Mobil(String namaKendaraan, double hargaSewaPerHari, int jumlahPintu) {
        super(namaKendaraan, hargaSewaPerHari);               // panggil constructor parent
        this.jumlahPintu = jumlahPintu;
    }

    public int  getJumlahPintu()           { return jumlahPintu; }
    public void setJumlahPintu(int pintu)  { this.jumlahPintu = pintu; }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("  Jenis         : Mobil");
        System.out.println("  Jumlah Pintu  : " + jumlahPintu + " pintu");
        System.out.println("==============================");
    }
}