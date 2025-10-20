package uts.models;

public class Pesawat extends Kendaraan implements Kargoable{
    private Boolean tempur;

  public Pesawat(BahanBakar bahanBakar, String namaKendaraan, int kapasitasOrang, int jumlahRoda, boolean tempur) {
    super(BahanBakar.AVTUR, namaKendaraan, kapasitasOrang, jumlahRoda);
    this.tempur = tempur;
  }

  @Override
  public void loadKargo(){
    System.out.println("Masukk");
  }

  @Override
  public void unloadKargo(){
    System.out.println("Eak");
  }

  @Override
  public String getDetails() {
    return "Pesawat "+ super.getNamaKendaraan()+", "+super.getkapasitasOrang()+ ", Jumlah Roda:" + super.getJumlahRoda();
  }

}
