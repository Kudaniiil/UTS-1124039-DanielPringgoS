package uts.models;

public class Mobil extends Kendaraan {

    public Mobil(BahanBakar bahanBakar,String namaKendaraan, int kapasitasOrang, int jumlahRoda) {
        super(bahanBakar, namaKendaraan, kapasitasOrang, 4);
    }


    @Override
    public String getDetails() {
        return "Mobil "+super.getNamaKendaraan()+", "+super.getkapasitasOrang()+ ", Jumlah Roda:" + super.getJumlahRoda();
    }
} 
