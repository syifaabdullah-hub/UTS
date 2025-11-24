package perpustakaan;

/**
 * Class Peminjaman menunjukkan relasi Composition antara:
 * - Anggota
 * - Buku
 *
 * Peminjaman membutuhkan kedua objek tersebut untuk dibuat.
 */
public class Peminjaman {
    
      // Relasi Composition (Peminjaman memiliki Buku dan Anggota)
    private Anggota anggota;
    private Buku buku;
    private String tanggalPinjam;
    
     /**
     * Constructor menerima objek Anggota dan Buku.
     * Menunjukkan bahwa Peminjaman tidak bisa dibuat tanpa keduanya.
     * @param anggota
     * @param buku
     * @param tanggalPinjam
     */
    public Peminjaman(Anggota anggota, Buku buku, String tanggalPinjam) {
        this.anggota = anggota;
        this.buku = buku;
        this.tanggalPinjam = tanggalPinjam;
    }

        // Getter untuk mengambil buku yang dipinjam (dipakai di cekStatusBuku)
    public Buku getBuku() { return buku; }

    /**
     * Menampilkan informasi lengkap peminjaman.
     */
    public void tampilkanInfo() {
        System.out.println("=== DATA PEMINJAMAN ===");
        System.out.println("Anggota : " + anggota.getNama());
        System.out.println("Buku    : " + buku.getJudul());
        System.out.println("Tanggal : " + tanggalPinjam);
    }
}
