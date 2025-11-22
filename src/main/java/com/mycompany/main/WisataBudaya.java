/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author LENOVO
 */
public class WisataBudaya extends PaketWisata {
    private String situsWarisan;   // nama situs budaya/warisan
    private String pemanduLokal;   // nama pemandu lokal (atau deskripsi)
    private boolean transportTermasuk; // apakah transport termasuk

    public WisataBudaya(String id, String nama, double harga, int durasiHari, int kuota,
                        String situsWarisan, String pemanduLokal, boolean transportTermasuk) {
        super(id, nama, harga, durasiHari, kuota);
        this.situsWarisan = situsWarisan;
        this.pemanduLokal = pemanduLokal;
        this.transportTermasuk = transportTermasuk;
    }

    // Getter & Setter
    public String getSitusWarisan() { return situsWarisan; }
    public void setSitusWarisan(String situsWarisan) { this.situsWarisan = situsWarisan; }

    public String getPemanduLokal() { return pemanduLokal; }
    public void setPemanduLokal(String pemanduLokal) { this.pemanduLokal = pemanduLokal; }

    public boolean isTransportTermasuk() { return transportTermasuk; }
    public void setTransportTermasuk(boolean transportTermasuk) { this.transportTermasuk = transportTermasuk; }

    // Method tambahan 1
    public void tampilkanRincianBudaya() {
        System.out.println("Situs Warisan : " + situsWarisan);
        System.out.println("Pemandu Lokal : " + pemanduLokal);
        System.out.println("Transport     : " + (transportTermasuk ? "Termasuk" : "Tidak"));
    }

    // Method tambahan 2
    public void aktivitasContoh() {
        System.out.println("Aktivitas: Tur museum, pertunjukan kesenian, workshop kerajinan.");
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("=== Wisata Budaya ===");
        super.tampilkanInfo();
        tampilkanRincianBudaya();
    }

    @Override
    public String tipe() {
        return "Wisata Budaya";
    } 
}
