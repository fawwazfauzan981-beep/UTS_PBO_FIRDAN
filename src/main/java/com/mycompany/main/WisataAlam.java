/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author LENOVO
 */
public class WisataAlam extends PaketWisata {
  // Atribut tambahan (private)
    private String lokasi;           // lokasi wisata alam
    private String tingkatKesulitan;  // mudah/sedang/sulit
    private boolean guideDisediakan;  // apakah guide disediakan

    // Constructor berparameter (memanggil constructor superclass)
    public WisataAlam(String id, String nama, double harga, int durasiHari, int kuota,
                      String lokasi, String tingkatKesulitan, boolean guideDisediakan) {
        super(id, nama, harga, durasiHari, kuota); // panggil constructor PaketWisata
        this.lokasi = lokasi;
        this.tingkatKesulitan = tingkatKesulitan;
        this.guideDisediakan = guideDisediakan;
    }

    // Getter & Setter
    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }

    public String getTingkatKesulitan() { return tingkatKesulitan; }
    public void setTingkatKesulitan(String tingkatKesulitan) { this.tingkatKesulitan = tingkatKesulitan; }

    public boolean isGuideDisediakan() { return guideDisediakan; }
    public void setGuideDisediakan(boolean guideDisediakan) { this.guideDisediakan = guideDisediakan; }

    // Method tambahan 1: menampilkan rincian khusus WisataAlam
    public void tampilkanRincianAlam() {
        System.out.println("Lokasi           : " + lokasi);
        System.out.println("Tingkat Kesulitan: " + tingkatKesulitan);
        System.out.println("Guide Disediakan : " + (guideDisediakan ? "Ya" : "Tidak"));
    }

    // Method tambahan 2: aktivitas contoh
    public void aktivitasContoh() {
        System.out.println("Aktivitas: Trekking, Camping, Observasi Flora & Fauna.");
    }

    // Override method tampilkanInfo untuk menambahkan rincian khusus
    @Override
    public void tampilkanInfo() {
        System.out.println("=== Wisata Alam ===");
        super.tampilkanInfo();     // panggil method dari superclass
        tampilkanRincianAlam();    // tambahkan info khusus alam
    }

    @Override
    public String tipe() {
        return "Wisata Alam";
    }  
}
