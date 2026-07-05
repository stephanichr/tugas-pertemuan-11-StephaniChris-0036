// Membuat kelas Anggota sebagai objek penampung data
public class Anggota {
    // Properti untuk menyimpan nama, ID, dan jenis anggota
    private String nama;
    private String id;
    private String jenis;

    // Constructor untuk mengisi data Anggota saat objek pertama kali dibuat
    public Anggota(String nama, String id, String jenis) {
        this.nama = nama; // Mengisi properti nama
        this.id = id;     // Mengisi properti id
        this.jenis = jenis; // Mengisi properti jenis
    }

    // Method getter untuk mengambil nilai nama
    public String getNama() {
        return nama; 
    }

    // Method getter untuk mengambil nilai ID
    public String getId() {
        return id; 
    }

    // Method getter untuk mengambil nilai jenis anggota
    public String getJenis() {
        return jenis; 
    }
}