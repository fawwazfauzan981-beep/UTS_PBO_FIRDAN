/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author LENOVO
 */
public class PaketWisata {
    // Atribut private (enkapsulasi)
    private String id;         // unik identifier paket
    private String nama;       // nama paket wisata
    private double harga;      // harga paket (dalam rupiah)
    private int durasiHari;    // durasi paket dalam hari
    private int kuota;         // kuota peserta yang tersedia

    // Constructor berparameter (wajib)
    public PaketWisata(String id, String nama, double harga, int durasiHari, int kuota) {
        this.id = id;                 // set id paket
        this.nama = nama;             // set nama paket
        this.harga = harga;           // set harga
        this.durasiHari = durasiHari; // set durasi
        this.kuota = kuota;           // set kuota awal
    }

    // Getter dan Setter (enkapsulasi: akses lewat method)
    public String getId() { return id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }

    public int getDurasiHari() { return durasiHari; }
    public void setDurasiHari(int durasiHari) { this.durasiHari = durasiHari; }

    public int getKuota() { return kuota; }
    public void setKuota(int kuota) { this.kuota = kuota; }

    // Method tambahan 1: menampilkan informasi dasar paket
    public void tampilkanInfo() {
        System.out.println("ID     : " + id);
        System.out.println("Nama   : " + nama);
        System.out.println("Harga  : Rp " + harga);
        System.out.println("Durasi : " + durasiHari + " hari");
        System.out.println("Kuota  : " + kuota);
    }

    // Method tambahan 2: cek ketersediaan kuota
    public boolean tersedia() {
        return kuota > 0;
    }

    // Method tambahan 3: pesan satu kursi (mengurangi kuota jika tersedia)
    public boolean pesanSatu() {
        if (tersedia()) {
            kuota--; // kuota berkurang
            return true;
        }
        return false;
    }

    // Method tambahan 4: batalkan pesan (menambah kuota kembali)
    public void batalkanPesan() {
        kuota++;
    }

    // Method yang bisa dioverride oleh subclass untuk menampilkan tipe
    public String tipe() {
        return "PaketUmum";
    } 
}
