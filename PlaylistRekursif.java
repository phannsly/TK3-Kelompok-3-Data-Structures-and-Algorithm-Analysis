import java.util.Arrays;

/**
 * KELOMPOK 3
 * 1. Stephanie Rosalind Hulu (2902773375)
 * 2. Muhammad Aryazid (2902789846)
 * 3. Faisal Abdul Rahman (2902789783)
 * 4. Rahmad Rizki (2902791402)
 * 5. Rafi Bagus Prayoga (2902792323)
 *
 */
public class PlaylistRekursif {

    // Menghitung total durasi playlist menggunakan rekursi.
    // Base case: jika n = 0, tidak ada lagu lagi yang perlu dijumlahkan, maka hasilnya 0.
    // Recursive case: durasi lagu terakhir (index n-1) dijumlahkan dengan hasil totalDurasi
    // dari lagu-lagu sebelumnya.
    // Kompleksitas waktu O(n) karena rekursi dipanggil sebanyak n kali dengan pekerjaan
    // konstan di tiap pemanggilan, dan kompleksitas ruang juga O(n) akibat penumpukan
    // call stack hingga kedalaman n.
    static double totalDurasi(Lagu[] list, int n) {
        if (n == 0) {
            return 0.0;
        }
        return list[n - 1].getDurasi() + totalDurasi(list, n - 1);
    }

    // Menampilkan daftar lagu secara terbalik (reverse traversal) menggunakan rekursi.
    // Base case: jika index < 0, artinya seluruh lagu sudah ditampilkan, maka fungsi berhenti.
    // Recursive case: lagu pada posisi index dicetak terlebih dahulu, baru kemudian rekursi
    // dipanggil untuk index-1. Karena lagu terakhir dicetak paling awal, urutannya otomatis
    // menjadi terbalik.
    // Kompleksitas waktu O(n) dan kompleksitas ruang O(n) untuk call stack.
    static void tampilkanMundur(Lagu[] list, int index) {
        if (index < 0) {
            return;
        }
        System.out.println((index + 1) + ". " + list[index].getJudul());
        tampilkanMundur(list, index - 1);
    }

    // Mencari durasi lagu terpanjang di antara lagu index 0 sampai index yang diberikan,
    // menggunakan rekursi.
    // Base case: jika index == 0, hanya ada satu lagu yang dibandingkan (lagu pertama),
    // sehingga durasi lagu tersebut menjadi hasilnya.
    // Recursive case: durasi lagu pada posisi index dibandingkan dengan hasil pencarian
    // durasi terpanjang dari lagu-lagu sebelumnya, kemudian diambil nilai yang lebih besar.
    // Sama seperti dua fungsi sebelumnya, kompleksitas waktu dan ruangnya O(n).
    static double cariDurasiTerpanjang(Lagu[] list, int index) {
        if (index == 0) {
            return list[0].getDurasi();
        }
        double durasiSisa = cariDurasiTerpanjang(list, index - 1);
        return Math.max(list[index].getDurasi(), durasiSisa);
    }

    // Fungsi bantu, bukan rekursif, untuk mendapatkan objek Lagu (judul dan artis)
    // dari lagu dengan durasi terpanjang, dengan memanfaatkan nilai maksimum yang
    // sudah dihitung oleh cariDurasiTerpanjang() di atas.
    static Lagu cariLaguTerpanjang(Lagu[] list, int n) {
        double maxDurasi = cariDurasiTerpanjang(list, n - 1);
        for (int i = 0; i < n; i++) {
            if (list[i].getDurasi() == maxDurasi) {
                return list[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {

        Lagu[] playlistLengkap = {
                // Data asli dari Tugas Kelompok 1
                new Lagu("Brutal", "Olivia Rodrigo", 2.23),
                new Lagu("Ocean and Engines", "Niki", 5.36),
                new Lagu("Hampstead", "Ariana Grande", 3.36),
                // Lagu tambahan agar pengujian n=5 dan n=10 sesuai instruksi soal dapat dilakukan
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
            Lagu[] playlist = Arrays.copyOf(playlistLengkap, n);

            System.out.println("Jumlah lagu : " + n);

            // Mengukur waktu eksekusi totalDurasi()
            long startTotal = System.nanoTime();
            double total = totalDurasi(playlist, playlist.length);
            long endTotal = System.nanoTime();
            double waktuTotal = (endTotal - startTotal) / 1_000_000.0;

            System.out.printf("Total durasi      : %.2f menit%n", total);

            // Mengukur waktu eksekusi cariLaguTerpanjang()
            long startMax = System.nanoTime();
            Lagu terpanjang = cariLaguTerpanjang(playlist, playlist.length);
            long endMax = System.nanoTime();
            double waktuMax = (endMax - startMax) / 1_000_000.0;

            System.out.println("Lagu terpanjang   : \"" + terpanjang.getJudul()
                    + "\" - " + terpanjang.getArtis()
                    + " (" + terpanjang.getDurasi() + " menit)");

            // Mengukur waktu eksekusi tampilkanMundur()
            System.out.println("Daftar lagu (ditampilkan terbalik):");
            long startMundur = System.nanoTime();
            tampilkanMundur(playlist, playlist.length - 1);
            long endMundur = System.nanoTime();
            double waktuMundur = (endMundur - startMundur) / 1_000_000.0;

            System.out.printf("Execution Time (totalDurasi)         : %.4f ms%n", waktuTotal);
            System.out.printf("Execution Time (tampilkanMundur)     : %.4f ms%n", waktuMundur);
            System.out.printf("Execution Time (cariDurasiTerpanjang): %.4f ms%n", waktuMax);
            System.out.println();
        }
    }
}