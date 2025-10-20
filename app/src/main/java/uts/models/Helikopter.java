package uts.models;

public class Helikopter extends Kendaraan implements Kargoable {

    private int jumlahBalingBaling;
    public Helikopter(BahanBakar bahanBakar,String namaKendaraan, int kapasitasOrang, int jumlahBalingBaling) {
        super(BahanBakar.AVTUR, namaKendaraan, kapasitasOrang, jumlahBalingBaling);
    }
    
    @Override
    public void loadKargo() {
        System.out.println("Masukkk");
    }
    
    @Override
    public void unloadKargo() {
        System.out.println("Lipat Kiri, Lipat Kanan.");
    }

    @Override
    public String getDetails(){
        return "Helikopter " + super.getNamaKendaraan()+", "+super.getkapasitasOrang()+ ", Jumlah Roda:" + super.getJumlahRoda();
    }
}
