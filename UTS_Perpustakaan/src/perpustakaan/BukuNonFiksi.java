package perpustakaan;

/**
 * BukuNonFiksi adalah subclass dari Buku.
 * Menambahkan atribut kategori untuk membedakan jenis buku non-fiksi.
 */
public class BukuNonFiksi extends Buku {
    
    // Atribut tambahan khusus buku non-fiksi
    private String kategori;

     /**
     * Constructor berparameter.
     * Memanggil constructor superclass menggunakan super().
     * @param id
     * @param judul
     * @param penulis
     * @param kategori
     */
    public BukuNonFiksi(String id, String judul, String penulis, String kategori) {
        super(id, judul, penulis);
        this.kategori = kategori;
    }

    /**
     *
     * @return
     */
    @Override
    public String info() {
        return super.info() + ", Kategori: " + kategori;
    }
}

