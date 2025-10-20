package uts.controller;

import java.util.List;
import java.util.ArrayList;

import uts.models.Kendaraan;
import uts.models.Truk;
import uts.models.Mobil;
import uts.models.Helikopter;
import uts.models.Pesawat;
import uts.models.BahanBakar;

public class KendaraanController {

    List<Kendaraan> kendaraan;

    public KendaraanController() {
        this.kendaraan = new ArrayList<>();
    }

    // Mobil
    public void addMobil(BahanBakar bahanBakar, String namaKendaraan, int kapasitasOrang, int jumlahRoda) {
            this.kendaraan.add(new Mobil(bahanBakar, namaKendaraan, kapasitasOrang, 4));
    }

    // Truk
    public void addTruk(BahanBakar bahanBakar, String namaKendaraan, int kapasitasOrang, int jumlahRoda) {
        this.kendaraan.add(new Truk(BahanBakar.DIESEL, namaKendaraan, 3, jumlahRoda));
    }

    // Helikopter
    public void addHelikopter(BahanBakar bahanBakar, String namaKendaraan, int kapasitasOrang, int jumlahBalingBaling) {
        this.kendaraan.add(new Helikopter(BahanBakar.AVTUR, namaKendaraan, kapasitasOrang, jumlahBalingBaling));
    }
    //pesawat
    public void addPesawat(BahanBakar bahanBakar, String namaKendaraan, int kapasitasOrang, int jumlahRoda, boolean tempur ) {
        this.kendaraan.add(new Pesawat(BahanBakar.AVTUR, namaKendaraan, kapasitasOrang, jumlahRoda, true));
    }
    public List<Kendaraan> getAll() {
        return this.kendaraan;
    }
}
