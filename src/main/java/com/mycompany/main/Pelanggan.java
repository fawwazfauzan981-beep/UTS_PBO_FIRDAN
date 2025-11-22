/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author LENOVO
 */
import java.util.ArrayList;
import java.util.List;

public class Pelanggan {
   private String id;                 // id pelanggan (unik)
    private String nama;               // nama pelanggan
    private String telepon;            // nomor telepon
    private List<PaketWisata> pesanan; // daftar referensi PaketWisata (aggregation)

    // Constructor berparameter
    public Pelanggan(String id, String nama, String telepon) {
        this.id = id;
        this.nama = nama;
        this.telepon = telepon;
        this.pesanan = new ArrayList<>(); // inisialisasi list (kosong)
    }

    // Getter & Setter
    public String getId() { return id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getTelepon() { return telepon; }
    public void setTelepon(String telepon) { this.telepon = telepon; }

    public List<PaketWisata> getPesanan() { return pesanan; }

    // Method tambahan 1: tambah pesanan (aggregation: referensi ke PaketWisata)
    public void tambahPesanan(PaketWisata paket) {
        if (paket == null) {
            System.out.println("Paket tidak valid.");
            return;
        }
        if (paket.pesanSatu()) { // coba pesan pada paket (mengurangi kuota)
            pesanan.add(paket); // tambah referensi paket ke daftar pesanan pelanggan
            System.out.println("Pesanan berhasil: " + paket.getNama());
        } else {
            System.out.println("Gagal pesan: kuota paket habis.");
        }
    }

    // Method tambahan 2: batalkan pesanan berdasarkan id paket
    public void batalkanPesanan(String paketId) {
        PaketWisata ditemukan = null;
        for (PaketWisata p : pesanan) {
            if (p.getId().equalsIgnoreCase(paketId)) {
                ditemukan = p;
                break;
            }
        }
        if (ditemukan != null) {
            ditemukan.batalkanPesan(); // tambahkan kuota kembali
            pesanan.remove(ditemukan);
            System.out.println("Pembatalan berhasil: " + ditemukan.getNama());
        } else {
            System.out.println("Pesanan tidak ditemukan.");
        }
    }

    // Method tambahan 3: tampilkan semua pesanan pelanggan
    public void tampilkanPesanan() {
        System.out.println("Pelanggan: " + nama + " (ID: " + id + ")");
        if (pesanan.isEmpty()) {
            System.out.println("Belum ada pesanan.");
            return;
        }
        for (PaketWisata p : pesanan) {
            System.out.println("- " + p.getId() + " | " + p.getNama() + " | " + p.tipe());
        }
    }

    // Utility: apakah pelanggan punya pesanan tertentu?
    public boolean memilikiPesanan(String paketId) {
        for (PaketWisata p : pesanan) {
            if (p.getId().equalsIgnoreCase(paketId)) return true;
        }
        return false;
    } 
}
