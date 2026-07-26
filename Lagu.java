/**
 * KELOMPOK 3
 * 1. Stephanie Rosalind Hulu (2902773375)
 * 2. Muhammad Aryazid (2902789846)
 * 3. Faisal Abdul Rahman (2902789783)
 * 4. Rahmad Rizki (2902791402)
 * 5. Rafi Bagus Prayoga (2902792323)
 */

// Class Lagu (reuse dari Tugas Kelompok 1)
public class Lagu {
    // Enkapsulasi: atribut dibuat private
    private String judul;
    private String artis;
    private double durasi; // dalam menit

    // Constructor
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter
    public String getJudul() {
        return judul;
    }

    public String getArtis() {
        return artis;
    }

    public double getDurasi() {
        return durasi;
    }

    // Setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setArtis(String artis) {
        this.artis = artis;
    }

    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Method untuk menampilkan informasi lengkap lagu
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.println("Durasi : " + durasi + " menit");
        System.out.println("------------------------------");
    }
}