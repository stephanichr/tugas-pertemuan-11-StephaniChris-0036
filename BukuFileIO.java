public class BukuFileIO {
    private static final String FILE_NAME = "peminjaman_buku.txt";

    // Method Simpan
    public static void simpanAnggota(String nama, String id, String jenis) {
        // Tulis alamat paket lengkap 'java.io.' sebelum nama kelas FileWriter dan BufferedWriter
        try (java.io.FileWriter fw = new java.io.FileWriter(FILE_NAME, true);
             java.io.BufferedWriter bw = new java.io.BufferedWriter(fw)) {
            
            bw.write(nama + ";" + id + ";" + jenis);
            bw.newLine();
            
        } catch (java.io.IOException e) { // Baris catch juga wajib menggunakan nama paket lengkap
            System.out.println("Gagal menulis data ke file: " + e.getMessage());
        }
    }

    // Method Baca
    public static void bacaAnggota() {
        // Menggunakan alamat paket lengkap untuk FileReader dan BufferedReader
        try (java.io.FileReader fr = new java.io.FileReader(FILE_NAME);
             java.io.BufferedReader br = new java.io.BufferedReader(fr)) {
            
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] kolom = baris.split(";");
                
                if (kolom.length == 3) {
                    String nama = kolom[0];
                    String id = kolom[1];
                    String jenis = kolom[2];

                    if (jenis.equalsIgnoreCase("Mahasiswa")) {
                        System.out.println(">> [Kategori: MAHASISWA] -> " + nama + " (ID: " + id + ")");
                    } else if (jenis.equalsIgnoreCase("Dosen")) {
                        System.out.println(">> [Kategori: DOSEN]     -> " + nama + " (ID: " + id + ")");
                    } else if (jenis.equalsIgnoreCase("Karyawan")) {
                        System.out.println(">> [Kategori: KARYAWAN]  -> " + nama + " (ID: " + id + ")");
                    }
                }
            }
        } catch (java.io.IOException e) { // Baris catch juga wajib menggunakan nama paket lengkap
            System.out.println("Gagal membaca file: " + e.getMessage());
        }
    }
}