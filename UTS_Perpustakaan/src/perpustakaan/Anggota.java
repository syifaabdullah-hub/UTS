package perpustakaan;

/**
 * Class Anggota menyimpan data anggota perpustakaan.
 * Digunakan pada class Peminjaman (Composition).
 */
public class Anggota {
    
     // Atribut private (encapsulation)
    private String idAnggota;
    private String nama;

    /**
     * Constructor untuk mengisi data anggota.
     * @param idAnggota
     * @param nama
     */
    public Anggota(String idAnggota, String nama) {
        this.idAnggota = idAnggota;
        this.nama = nama;
    }

       // Getter (tidak ada setter karena data anggota jarang berubah)
    public String getIdAnggota() { return idAnggota; }
    public String getNama() { return nama; }
}

