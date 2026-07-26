import java.util.Arrays;

/**
 * KELOMPOK 3
 * 1. Stephanie Rosalind Hulu (2902773375)
 * 2. Muhammad Aryazid (2902789846)
 * 3. Faisal Abdul Rahman (2902789783)
 * 4. Rahmad Rizki (2902791402)
 * 5. Rafi Bagus Prayoga (2902792323)
 */

// Class Lagu 
class Lagu {
    // Enkapsulasi dimana atribut dibuat private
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

/**
 * Class PlaylistRekursif
 * Berisi kumpulan fungsi rekursif untuk menganalisis sebuah playlist
 * lagu (array of Lagu), beserta pengukuran waktu eksekusinya.
 */
public class PlaylistRekursif {

    // ==================================================================
    // FUNGSI 1: totalDurasi
    // ------------------------------------------------------------------
    // Tujuan          : Menghitung total durasi dari n lagu pertama
    //                    pada array 'list' secara rekursif.
    //
    // Base case       : n == 0  -> tidak ada lagu lagi yang dijumlahkan,
    //                    maka total durasi = 0.
    // Recursive case  : n > 0   -> durasi lagu ke-(n-1) dijumlahkan
    //                    dengan hasil totalDurasi dari (n-1) lagu
    //                    sebelumnya. Setiap pemanggilan mengurangi
    //                    ukuran masalah sebesar 1, sehingga rekursi
    //                    pasti berhenti di base case (n = 0).
    //
    // Kompleksitas Waktu : T(n) = T(n-1) + O(1)  =>  O(n)
    //   (setiap pemanggilan hanya melakukan 1 operasi penjumlahan,
    //    dan rekursi dipanggil sebanyak n kali)
    // Kompleksitas Ruang : O(n) karena setiap pemanggilan rekursif
    //   menambah 1 frame baru pada call stack sampai kedalaman n.
    // ==================================================================
    static double totalDurasi(Lagu[] list, int n) {
        if (n == 0) {
            // base case
            return 0.0;
        }
        // recursive case
        return list[n - 1].getDurasi() + totalDurasi(list, n - 1);
    }

    // ==================================================================
    // FUNGSI 2: tampilkanMundur
    // ------------------------------------------------------------------
    // Tujuan          : Menampilkan daftar lagu secara terbalik
    //                    (reverse traversal), mulai dari index yang
    //                    diberikan sampai index ke-0.
    //
    // Base case       : index < 0 -> tidak ada lagu lagi untuk
    //                    ditampilkan, maka fungsi langsung berhenti
    //                    (return tanpa melakukan apa-apa).
    // Recursive case  : index >= 0 -> tampilkan lagu pada posisi
    //                    'index' terlebih dahulu (nomor urut = index+1),
    //                    baru kemudian panggil rekursi untuk index-1.
    //                    Karena elemen paling akhir (index terbesar)
    //                    dicetak lebih dulu, hasilnya otomatis berupa
    //                    urutan terbalik.
    //
    // Kompleksitas Waktu : T(n) = T(n-1) + O(1)  =>  O(n)
    // Kompleksitas Ruang : O(n) untuk call stack.
    // ==================================================================
    static void tampilkanMundur(Lagu[] list, int index) {
        if (index < 0) {
            // base case
            return;
        }
        // posisi paling akhir tercetak duluan (terbalik)
        System.out.println((index + 1) + ". " + list[index].getJudul());
        // recursive case
        tampilkanMundur(list, index - 1);
    }

    // ==================================================================
    // FUNGSI 3: cariDurasiTerpanjang
    // ------------------------------------------------------------------
    // Tujuan          : Mencari durasi lagu terpanjang di antara lagu
    //                    index ke-0 sampai index yang diberikan, secara
    //                    rekursif.
    //
    // Base case       : index == 0 -> hanya ada satu lagu yang dicek
    //                    (lagu pertama), maka durasi terpanjang sejauh
    //                    ini adalah durasi lagu tersebut.
    // Recursive case  : index > 0 -> bandingkan durasi lagu pada
    //                    posisi 'index' dengan hasil pencarian durasi
    //                    terpanjang dari (index-1) lagu sebelumnya,
    //                    lalu ambil nilai yang lebih besar.
    //
    // Kompleksitas Waktu : T(n) = T(n-1) + O(1)  =>  O(n)
    // Kompleksitas Ruang : O(n) untuk call stack.
    // ==================================================================
    static double cariDurasiTerpanjang(Lagu[] list, int index) {
        if (index == 0) {
            // base case
            return list[0].getDurasi();
        }
        // recursive case
        double durasiSisa = cariDurasiTerpanjang(list, index - 1);
        return Math.max(list[index].getDurasi(), durasiSisa);
    }

    // ------------------------------------------------------------------
    // Fungsi pembantu (tidak rekursif) berguna untuk mengetahui judul
    // & artis dari lagu dengan durasi terpanjang, dengan memanfaatkan
    // nilai maksimum yang sudah dihitung oleh cariDurasiTerpanjang()
    // Fungsi rekursif utama tetap sesuai signature soal (mengembalikan double).
    // ------------------------------------------------------------------
    static Lagu cariLaguTerpanjang(Lagu[] list, int n) {
        double maxDurasi = cariDurasiTerpanjang(list, n - 1);
        for (int i = 0; i < n; i++) {
            if (list[i].getDurasi() == maxDurasi) {
                return list[i];
            }
        }
        return null;
    }

    // ==================================================================
    // MAIN PROGRAM
    // Menjalankan analisis rekursif + pengukuran waktu eksekusi untuk
    // beberapa ukuran data berbeda (n = 3, 5, 10) sesuai instruksi tugas.
    // ==================================================================
    public static void main(String[] args) {

        Lagu[] playlistLengkap = {
                // --- data asli Tugas Kelompok 1 ---
                new Lagu("Brutal", "Olivia Rodrigo", 2.23),
                new Lagu("Ocean and Engines", "Niki", 5.36),
                new Lagu("Hampstead", "Ariana Grande", 3.36),
                // --- placeholder tambahan (lagu populer) untuk uji n=5, n=10 ---
                new Lagu("Blinding Lights", "The Weeknd", 3.20),
                new Lagu("As It Was", "Harry Styles", 2.75),
                new Lagu("Flowers", "Miley Cyrus", 3.20),
                new Lagu("Anti-Hero", "Taylor Swift", 3.38),
                new Lagu("Cruel Summer", "Taylor Swift", 2.58),
                new Lagu("Levitating", "Dua Lipa", 3.40),
                new Lagu("Watermelon Sugar", "Harry Styles", 2.90)
        };

        int[] ukuranUji = {3, 5, 10};

        System.out.println("=== ANALISIS REKURSIF PLAYLIST ===\n");

        for (int n : ukuranUji) {
            // Ambil n lagu pertama dari playlist lengkap
            Lagu[] playlist = Arrays.copyOf(playlistLengkap, n);

            System.out.println("Jumlah lagu : " + n + "");

            // 1. totalDurasi() + pengukuran waktu
            long startTotal = System.nanoTime();
            double total = totalDurasi(playlist, playlist.length);
            long endTotal = System.nanoTime();
            double waktuTotal = (endTotal - startTotal) / 1_000_000.0; // ms

            System.out.printf("Total durasi      : %.2f menit%n", total);

            // 2. cariDurasiTerpanjang() + pengukuran waktu
            long startMax = System.nanoTime();
            Lagu terpanjang = cariLaguTerpanjang(playlist, playlist.length);
            long endMax = System.nanoTime();
            double waktuMax = (endMax - startMax) / 1_000_000.0; // ms

            System.out.println("Lagu terpanjang   : \"" + terpanjang.getJudul()
                    + "\" - " + terpanjang.getArtis()
                    + " (" + terpanjang.getDurasi() + " menit)");

            // 3. tampilkanMundur() + pengukuran waktu
            System.out.println("Daftar lagu (ditampilkan terbalik):");
            long startMundur = System.nanoTime();
            tampilkanMundur(playlist, playlist.length - 1);
            long endMundur = System.nanoTime();
            double waktuMundur = (endMundur - startMundur) / 1_000_000.0; // ms

            // Ringkasan waktu eksekusi 
            System.out.printf("Execution Time (totalDurasi)         : %.4f ms%n", waktuTotal);
            System.out.printf("Execution Time (tampilkanMundur)     : %.4f ms%n", waktuMundur);
            System.out.printf("Execution Time (cariDurasiTerpanjang): %.4f ms%n", waktuMax);
            System.out.println();
        }
    }
}