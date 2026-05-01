public class Motor extends Kendaraan {

    private String jenisMotor;  

    public Motor(String idKendaraan, String namaKendaraan,
                 double hargaSewaPerHari, String jenisMotor) {
        super(idKendaraan, namaKendaraan, hargaSewaPerHari);  
        this.jenisMotor = jenisMotor;
    }

    public Motor(String namaKendaraan, double hargaSewaPerHari, String jenisMotor) {
        super(namaKendaraan, hargaSewaPerHari);
        this.jenisMotor = jenisMotor;
    }

    public String getJenisMotor()            { return jenisMotor; }
    public void   setJenisMotor(String jenis){ this.jenisMotor = jenis; }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();  
        System.out.println("  Jenis         : Motor");
        System.out.println("  Tipe Motor    : " + jenisMotor);
        System.out.println("==============================");
    }
}