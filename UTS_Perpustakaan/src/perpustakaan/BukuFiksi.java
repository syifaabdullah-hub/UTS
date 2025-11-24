package perpustakaan;

/**
 * BukuFiksi adalah subclass yang mewarisi Buku (inheritance).
 * Menambahkan atribut khusus yaitu genre.
 */
public class BukuFiksi extends Buku {
    
     // Atribut tambahan khusus buku fiksi
    private String genre;

     /**
     * Constructor berparameter.
     * Menggunakan super() untuk memanggil constructor Buku.
     * @param id
     * @param judul
     * @param penulis
     * @param genre
     */
    public BukuFiksi(String id, String judul, String penulis, String genre) {
        super(id, judul, penulis);
        this.genre = genre;
    }

    /**
     *
     * @return
     */
    @Override
    public String info() {
        return super.info() + ", Genre: " + genre;
    }
}
