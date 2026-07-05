public class Main {
    public static void main(String[] args) {
        // Tanpa import, langsung panggil java.io.File saat inisialisasi
        java.io.File fileLama = new java.io.File("peminjaman_buku.txt");
        
        // Logika hapus file lama jika ada
        if (fileLama.exists()) {
            fileLama.delete();
        }

        System.out.println("=== PROSES SIMPAN ANGGOTA KE FILE ===");
        BukuFileIO.simpanAnggota("Hendra Wijaya", "MHS-2026", "Mahasiswa");
        BukuFileIO.simpanAnggota("Prof. Handoko", "DSN-7721", "Dosen");
        BukuFileIO.simpanAnggota("Rina Amalia", "KRY-0043", "Karyawan");
        System.out.println("Berhasil menulis 3 data anggota ke 'peminjaman_buku.txt'\n");

        System.out.println("=== PROSES BACA & FILTER ANGGOTA DARI FILE ===");
        BukuFileIO.bacaAnggota();
    }
}