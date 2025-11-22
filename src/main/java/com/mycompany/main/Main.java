/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author LENOVO
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner in = new Scanner(System.in);
    private static List<PaketWisata> daftarPaket = new ArrayList<>();
    private static List<Pelanggan> daftarPelanggan = new ArrayList<>();
    
    public static void main(String[] args) {
         seedData(); // isi contoh data agar bisa dicoba langsung
        while (true) {
            tampilkanMenuUtama();
            String pilihan = in.nextLine().trim();
            switch (pilihan) {
                case "1": tambahDataPaket(); break;
                case "2": tampilkanSemuaPaket(); break;
                case "3": cariPaket(); break;
                case "4": ubahDataPaket(); break;
                case "5": cekStatusPaket(); break;
                case "6": manajemenPelangganMenu(); break;
                case "0": System.out.println("Keluar. Terima kasih."); return;
                default: System.out.println("Pilihan tidak valid.");
            }
            System.out.println();
        }
    }

    private static void tampilkanMenuUtama() {
        System.out.println("=== APLIKASI PAKET WISATA ===");
        System.out.println("1. Tambah Data Paket");
        System.out.println("2. Tampilkan Semua Paket");
        System.out.println("3. Cari Paket (ID)");
        System.out.println("4. Ubah Data Paket (ID)");
        System.out.println("5. Cek Status Paket & Booking");
        System.out.println("6. Menu Pelanggan");
        System.out.println("0. Keluar");
        System.out.print("Pilih > ");
    }

    private static void seedData() {
        daftarPaket.add(new WisataAlam("A001", "Pendakian Gunung", 500000, 2, 5, "Gunung X", "Sedang", true));
        daftarPaket.add(new WisataBudaya("B001", "Tur Candi", 250000, 1, 8, "Candi Y", "Pak Budi", true));
        daftarPelanggan.add(new Pelanggan("P001", "Andi", "081234567"));
    }

    // Tambah Paket
    private static void tambahDataPaket() {
        System.out.print("Tipe paket (1=Alam, 2=Budaya): ");
        String t = in.nextLine().trim();
        System.out.print("ID: "); String id = in.nextLine().trim();
        System.out.print("Nama: "); String nama = in.nextLine().trim();
        System.out.print("Harga: "); double harga = readDouble();
        System.out.print("Durasi hari: "); int durasi = readInt();
        System.out.print("Kuota: "); int kuota = readInt();

        if ("1".equals(t)) {
            System.out.print("Lokasi: "); String lokasi = in.nextLine().trim();
            System.out.print("Tingkat Kesulitan: "); String k = in.nextLine().trim();
            System.out.print("Guide disediakan? (y/n): "); boolean g = in.nextLine().trim().equalsIgnoreCase("y");
            daftarPaket.add(new WisataAlam(id, nama, harga, durasi, kuota, lokasi, k, g));
        } else {
            System.out.print("Situs Warisan: "); String situs = in.nextLine().trim();
            System.out.print("Pemandu Lokal: "); String p = in.nextLine().trim();
            System.out.print("Transport termasuk? (y/n): "); boolean tr = in.nextLine().trim().equalsIgnoreCase("y");
            daftarPaket.add(new WisataBudaya(id, nama, harga, durasi, kuota, situs, p, tr));
        }
        System.out.println("Paket berhasil ditambahkan.");
    }

    // Tampilkan semua paket
    private static void tampilkanSemuaPaket() {
        if (daftarPaket.isEmpty()) {
            System.out.println("Belum ada paket.");
            return;
        }
        for (PaketWisata p : daftarPaket) {
            p.tampilkanInfo();
            System.out.println("---------------------");
        }
    }

    // Cari paket ID
    private static PaketWisata cariPaketById(String id) {
        for (PaketWisata p : daftarPaket) {
            if (p.getId().equalsIgnoreCase(id)) return p;
        }
        return null;
    }

    private static void cariPaket() {
        System.out.print("Masukkan ID paket: ");
        String id = in.nextLine().trim();
        PaketWisata p = cariPaketById(id);
        if (p != null) p.tampilkanInfo();
        else System.out.println("Paket tidak ditemukan.");
    }

    // Ubah data paket (nama/harga/durasi/kuota)
    private static void ubahDataPaket() {
        System.out.print("Masukkan ID paket yang akan diubah: ");
        String id = in.nextLine().trim();
        PaketWisata p = cariPaketById(id);
        if (p == null) {
            System.out.println("Paket tidak ditemukan.");
            return;
        }
        System.out.print("Nama baru (enter=skip): "); String nama = in.nextLine().trim();
        if (!nama.isEmpty()) p.setNama(nama);
        System.out.print("Harga baru (enter=skip): "); String h = in.nextLine().trim();
        if (!h.isEmpty()) {
            try { p.setHarga(Double.parseDouble(h)); } catch (NumberFormatException ex){ System.out.println("Input harga tidak valid."); }
        }
        System.out.print("Durasi baru (enter=skip): "); String d = in.nextLine().trim();
        if (!d.isEmpty()) {
            try { p.setDurasiHari(Integer.parseInt(d)); } catch (NumberFormatException ex){ System.out.println("Input durasi tidak valid."); }
        }
        System.out.print("Kuota baru (enter=skip): "); String k = in.nextLine().trim();
        if (!k.isEmpty()) {
            try { p.setKuota(Integer.parseInt(k)); } catch (NumberFormatException ex){ System.out.println("Input kuota tidak valid."); }
        }
        System.out.println("Perubahan disimpan.");
    }

    // Cek status & booking
    private static void cekStatusPaket() {
        System.out.print("Masukkan ID paket untuk cek: ");
        String id = in.nextLine().trim();
        PaketWisata p = cariPaketById(id);
        if (p == null) { System.out.println("Paket tidak ditemukan."); return; }
        p.tampilkanInfo();
        System.out.println("Status: " + (p.tersedia() ? "Tersedia" : "Penuh"));
        System.out.print("Ingin memesan? (y/n): ");
        if (in.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.print("Masukkan ID pelanggan (atau 'new'): ");
            String pid = in.nextLine().trim();
            Pelanggan pel;
            if (pid.equalsIgnoreCase("new")) {
                pel = buatPelangganBaru();
            } else {
                pel = cariPelangganById(pid);
                if (pel == null) {
                    System.out.println("Pelanggan tidak ditemukan. Membuat pelanggan baru.");
                    pel = buatPelangganBaruWithId(pid);
                }
            }
            pel.tambahPesanan(p);
        }
    }

    // Menu Pelanggan (sub-menu)
    private static void manajemenPelangganMenu() {
        while (true) {
            System.out.println("=== MENU PELANGGAN ===");
            System.out.println("1. Tambah Pelanggan");
            System.out.println("2. Lihat Semua Pelanggan & Pesanan");
            System.out.println("3. Batalkan Pesanan Pelanggan");
            System.out.println("0. Kembali");
            System.out.print("Pilih > ");
            String c = in.nextLine().trim();
            switch (c) {
                case "1": buatPelangganBaru(); break;
                case "2": tampilkanSemuaPelanggan(); break;
                case "3": batalkanPesananPelanggan(); break;
                case "0": return;
                default: System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // CRUD Pelanggan helper
    private static Pelanggan buatPelangganBaru() {
        System.out.print("ID Pelanggan: "); String id = in.nextLine().trim();
        return buatPelangganBaruWithId(id);
    }

    private static Pelanggan buatPelangganBaruWithId(String id) {
        System.out.print("Nama: "); String nama = in.nextLine().trim();
        System.out.print("Telepon: "); String tel = in.nextLine().trim();
        Pelanggan p = new Pelanggan(id, nama, tel);
        daftarPelanggan.add(p);
        System.out.println("Pelanggan ditambahkan: " + nama);
        return p;
    }

    private static Pelanggan cariPelangganById(String id) {
        for (Pelanggan p : daftarPelanggan) if (p.getId().equalsIgnoreCase(id)) return p;
        return null;
    }

    private static void tampilkanSemuaPelanggan() {
        if (daftarPelanggan.isEmpty()) { System.out.println("Belum ada pelanggan."); return; }
        for (Pelanggan p : daftarPelanggan) {
            System.out.println("ID: " + p.getId() + " | Nama: " + p.getNama() + " | Tel: " + p.getTelepon());
            p.tampilkanPesanan();
            System.out.println("----------");
        }
    }

    private static void batalkanPesananPelanggan() {
        System.out.print("ID Pelanggan: "); String pid = in.nextLine().trim();
        Pelanggan p = cariPelangganById(pid);
        if (p == null) { System.out.println("Pelanggan tidak ditemukan."); return; }
        System.out.print("ID Paket yang ingin dibatalkan: "); String paketId = in.nextLine().trim();
        p.batalkanPesanan(paketId);
    }

    // Utility readInt & readDouble (aman)
    private static int readInt() {
        while (true) {
            String s = in.nextLine().trim();
            try { return Integer.parseInt(s); } catch (NumberFormatException e) { System.out.print("Input tidak valid. Masukkan angka: "); }
        }
    }

    private static double readDouble() {
        while (true) {
            String s = in.nextLine().trim();
            try { return Double.parseDouble(s); } catch (NumberFormatException e) { System.out.print("Input tidak valid. Masukkan angka (contoh: 100000): "); }
        }
    }
}
