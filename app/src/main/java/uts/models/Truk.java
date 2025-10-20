package uts.models;

public class Truk extends Kendaraan implements Kargoable {
    public Truk(BahanBakar bahanBakar, String namaKendaraan, int kapasitasOrang, int jumlahRoda) {
        super(BahanBakar.DIESEL, namaKendaraan, 3, jumlahRoda);
    }

    @Override
    public void loadKargo(){
        System.out.println("Bisa");
    }

    @Override
    public void unloadKargo(){
        System.out.println("Hayoloh");
    }

    @Override
    public String getDetails() {
        return "Truk " + super.getNamaKendaraan()+", "+super.getkapasitasOrang()+ ", Jumlah Roda:" + super.getJumlahRoda();
    }
    
}
