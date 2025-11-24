/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package perpustakaan;

/**
 *
 * @author MyBook Hype AMD
 */
import java.util.Scanner;

public class Main {

    static Buku[] daftarBuku = new Buku[100];
    static int jumlahBuku = 0;

    static Peminjaman[] daftarPinjam = new Peminjaman[100];
    static int jumlahPinjam = 0;

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        int pilih;
        do {
            System.out.println("\n====== MENU PERPUSTAKAAN ======");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Semua Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Ubah Data Buku");
            System.out.println("5. Cek Status Buku");
            System.out.println("6. Tambah Peminjaman");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");
            pilih = in.nextInt();
            in.nextLine();

            switch (pilih) {
                case 1: tambahBuku(); break;
                case 2: tampilBuku(); break;
                case 3: cariBuku(); break;
                case 4: ubahBuku(); break;
                case 5: cekStatusBuku(); break;
                case 6: tambahPeminjaman(); break;
                case 7: System.out.println("Keluar..."); break;
                default: System.out.println("Pilihan salah!");
            }
        } while (pilih != 7);
    }
    
    static void tambahBuku() {
        System.out.print("ID Buku: ");
        String id = in.nextLine();
        System.out.print("Judul: ");
        String j = in.nextLine();
        System.out.print("Penulis: ");
        String p = in.nextLine();

        System.out.println("Jenis Buku (1=Fiksi , 2=NonFiksi): ");
        int jenis = in.nextInt();
        in.nextLine();

        if (jenis == 1) {
            System.out.print("Genre: ");
            String g = in.nextLine();
            daftarBuku[jumlahBuku] = new BukuFiksi(id, j, p, g);
        } else {
            System.out.print("Kategori: ");
            String k = in.nextLine();
            daftarBuku[jumlahBuku] = new BukuNonFiksi(id, j, p, k);
        }

        jumlahBuku++;
        System.out.println("Buku berhasil ditambahkan!");
    }

    static void tampilBuku() {
        System.out.println("\n=== DAFTAR BUKU ===");
        if (jumlahBuku == 0) {
            System.out.println("Belum ada data.");
            return;
        }

        for (int i = 0; i < jumlahBuku; i++) {
            System.out.println(daftarBuku[i].info());
        }
    }

    static void cariBuku() {
        System.out.print("Masukkan ID Buku: ");
        String id = in.nextLine();

        for (int i = 0; i < jumlahBuku; i++) {
            if (daftarBuku[i].getId().equals(id)) {
                System.out.println("Ditemukan: " + daftarBuku[i].info());
                return;
            }
        }

        System.out.println("Buku tidak ditemukan.");
    }

    static void ubahBuku() {
        System.out.print("ID Buku yang diubah: ");
        String id = in.nextLine();

        for (int i = 0; i < jumlahBuku; i++) {
            if (daftarBuku[i].getId().equals(id)) {

                System.out.print("Judul baru: ");
                daftarBuku[i].setJudul(in.nextLine());

                System.out.print("Penulis baru: ");
                daftarBuku[i].setPenulis(in.nextLine());

                System.out.println("Data berhasil diubah.");
                return;
            }
        }

        System.out.println("Buku tidak ditemukan.");
    }

    static void cekStatusBuku() {
        System.out.print("ID Buku yang dicek: ");
        String id = in.nextLine();

        for (int i = 0; i < jumlahPinjam; i++) {
            if (daftarPinjam[i].getBuku().getId().equals(id)) {
                System.out.println("Status: SEDANG DIPINJAM!");
                return;
            }
        }

        System.out.println("Status: BUKU TERSEDIA.");
    }

        static void tambahPeminjaman() {
        System.out.println("\n=== TAMBAH PEMINJAMAN ===");

        if (jumlahBuku == 0) {
            System.out.println("Tidak ada buku tersedia untuk dipinjam.");
            return;
        }

        System.out.print("ID Anggota: ");
        String idA = in.nextLine();
        System.out.print("Nama Anggota: ");
        String nama = in.nextLine();

        Anggota anggota = new Anggota(idA, nama);

        // pilih buku
        System.out.print("Masukkan ID Buku yang ingin dipinjam: ");
        String idBuku = in.nextLine();

        Buku bukuDipilih = null;

        for (int i = 0; i < jumlahBuku; i++) {
            if (daftarBuku[i].getId().equals(idBuku)) {
                bukuDipilih = daftarBuku[i];
                break;
            }
        }

        if (bukuDipilih == null) {
            System.out.println("Buku tidak ditemukan.");
            return;
        }

        // Masukkan tanggal
        System.out.print("Tanggal Peminjaman: ");
        String tanggal = in.nextLine();

        // buat objek peminjaman
        daftarPinjam[jumlahPinjam] = new Peminjaman(anggota, bukuDipilih, tanggal);
        jumlahPinjam++;

        System.out.println("Peminjaman berhasil ditambahkan!");
    }

}

