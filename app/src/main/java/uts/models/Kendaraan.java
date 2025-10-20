package uts.models;

public abstract class Kendaraan {
    private BahanBakar bahanBakar;
    private String namaKendaraan;
    private int kapasitasOrang;
    private int jumlahRoda;

    public Kendaraan(BahanBakar bahanBakar,String namaKendaraan, int kapasitasOrang, int jumlahRoda) {
        this.bahanBakar = bahanBakar;
        this.namaKendaraan = namaKendaraan;
        this.kapasitasOrang = kapasitasOrang;
        this.jumlahRoda = jumlahRoda;
    }

    public int getkapasitasOrang() {
        return this.kapasitasOrang;
    }

    public String getNamaKendaraan() {
        return this.namaKendaraan;
    }

    public BahanBakar getBahanBakar() {
        return this.bahanBakar;
    }

    public int getJumlahRoda() {
        return this.jumlahRoda;
    }

    
    public String getBahanBakarString() {
        switch (this.bahanBakar) {
            case BENSIN:
                return "Bensin";
            case AVTUR:
                return "Avtur";
            case DIESEL:
                return "Diesel";
        }
        return "ETANOL 10%";
    }

    public abstract String getDetails();
}
