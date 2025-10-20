package uts.view;

import java.util.Comparator;
import java.util.List;

import uts.util.CLIUtil;
import uts.controller.KendaraanController;
import uts.models.BahanBakar;
import uts.models.Kendaraan;

public class KendaraanView {
    KendaraanController kendaraanController;

  public KendaraanView() {
    this.kendaraanController = new KendaraanController();
  }

   public void render() {
    this.printMenu();
    int menu = CLIUtil.getInt();
    while (menu != 0) {
      switch (menu) {
        case 1:
          this.handleTambahKendaraan();
          break;
        case 2:
          this.handlePrintKendaraan();
          break;
        case 3:
          this.handleSortKendaraan();
          break;
        case 0:
          return;
      }
      this.printMenu();
      menu = CLIUtil.getInt();
    }
  }

   private void printMenu() {
    System.out.println("Menu:");
    System.out.println("1. Tambah kendaraan");
    System.out.println("2. Tampilkan semua kendaraan");
    System.out.println("3. Urutkan kendaraan berdasarkan kapasitas");
    System.out.println("0. Keluar");

  }

  private void handleTambahKendaraan() {
    System.out.println("Menu:");
    System.out.println("1. Mobil");
    System.out.println("2. Truk");
    System.out.println("3. Pesawat");
    System.out.println("4. Helikopter");
    System.out.println("0. Keluar");
    int tipe = CLIUtil.getInt();
    BahanBakar bahanBakar = getMenuBahanBakar();
    String namaKendaraan = CLIUtil.askForString("Masukkan nama kendaraan: ");
    CLIUtil.getString();
    switch (tipe) {
      case 1:
        System.out.println("Masukkan Kapasitas Orang:");
        int kapasitasOrang = CLIUtil.getInt();
        kendaraanController.addMobil(bahanBakar, namaKendaraan, kapasitasOrang, 4);
        break;
      case 2:
        System.out.println("Masukan Jumlah Roda:");
        int jumlahRoda = CLIUtil.getInt();
        kendaraanController.addMobil(BahanBakar.DIESEL, namaKendaraan, 3, jumlahRoda);
        break;
      case 3:
        System.out.println("Masukan Kapasitas Orang:");
        int kapasitas = CLIUtil.getInt();
        System.out.println("Masukan Jumlah Roda:");
        int jumlah = CLIUtil.getInt();
        kendaraanController.addMobil(BahanBakar.AVTUR, namaKendaraan, kapasitas, jumlah);
        break;
      case 4:
        break;
    }
  }

  private void handlePrintKendaraan() {
    for (Kendaraan kendaraan : kendaraanController.getAll()){
      System.out.println(kendaraan.getDetails());
    }
  }

  private void handleSortKendaraan() {

  }

  private BahanBakar getMenuBahanBakar() {
    System.out.println("1. Bensin");
    System.out.println("2. Avtur");
    System.out.println("3. Diesel");
    int pilihan = CLIUtil.getInt();
    switch (pilihan) {
      case 1:
        return BahanBakar.BENSIN;
      case 2:
        return BahanBakar.AVTUR;
      case 3:
        return BahanBakar.DIESEL;
    }
    return BahanBakar.BENSIN;
  }
}
