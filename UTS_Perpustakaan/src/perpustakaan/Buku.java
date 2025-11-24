package perpustakaan;
/**
 * Class Buku adalah superclass yang menyimpan data umum sebuah buku.
 * Menerapkan enkapsulasi dengan atribut private dan getter/setter.
 */
public class Buku {
        // Atribut buku (private → enkapsulasi)
    private String id;
    private String judul;
    private String penulis;

     /**
     * Constructor berparameter untuk mengisi data buku saat objek dibuat.
     * @param id
     * @param judul
     * @param penulis
     */
    public Buku(String id, String judul, String penulis) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
    }

    // Getter untuk mengakses nilai atribut (encapsulation)
    public String getId() { return id; }
    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }

    // Setter digunakan untuk mengubah nilai atribut dengan aman
    public void setJudul(String j) { this.judul = j; }
    public void setPenulis(String p) { this.penulis = p; }

    /**
     * Method info() menampilkan informasi umum buku.
     * Di-override oleh subclass untuk menambahkan data spesifik.
     * @return 
     */
    public String info() {
        return "ID: " + id + ", Judul: " + judul + ", Penulis: " + penulis;
    }
}

