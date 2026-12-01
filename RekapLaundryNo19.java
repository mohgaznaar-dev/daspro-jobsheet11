import java.util.Scanner;

public class RekapLaundryNo19 {
    public static void inputDataBerat(Scanner sc, String[] layanan, String[] hari, int[][] data) {
        System.out.println("\n=== INPUT DATA BERAT CUCIAN (KG) ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  Hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    // Menampilkan seluruh data dalam bentuk tabel
    public static void tampilTabelData(String[] layanan, int[] hargaPerKg, String[] hari, int[][] data) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf(" %-8s", h);
        }
        System.out.printf(" %-10s%n", "Total(kg)");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf(" %-8d", data[i][j]);
            }
            int totalKg = totalPerLayanan(data, i);
            System.out.printf(" %-10d%n", totalKg);
        }
    }

    // Mengembalikan total berat cucian satu layanan selama periode hari yang ada
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    // Menampilkan layanan dengan total berat cucian tertinggi (nama layanan dan totalnya)
    public static void tampilLayananTertinggi(String[] layanan, int[][] data) {
        int idxTerbesar = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int totalSekarang = totalPerLayanan(data, i);
            if (totalSekarang > maxBerat) {
                maxBerat = totalSekarang;
                idxTerbesar = i;
            }
        }

        System.out.println("\nLayanan dengan total berat tertinggi: "
                + layanan[idxTerbesar] + " (" + maxBerat + " kg)");
    }

    // Mengembalikan indeks hari dengan total berat cucian terbesar
    public static int hariTersibuk(int[][] data) {
        int jumlahLayanan = data.length;
        int jumlahHari = data[0].length;

        int idxHariTerbesar = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < jumlahLayanan; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHariIni = 0;
            for (int i = 0; i < jumlahLayanan; i++) {
                totalHariIni += data[i][j];
            }
            if (totalHariIni > maxBeratHari) {
                maxBeratHari = totalHariIni;
                idxHariTerbesar = j;
            }
        }

        return idxHariTerbesar;
    }

    // Menghitung dan menampilkan pendapatan setiap layanan serta total pendapatan keseluruhan
    public static void tampilPendapatan(String[] layanan, int[] hargaPerKg, int[][] data) {
        System.out.println("\n=== REKAP PENDAPATAN LAUNDRY ===");
        long totalPendapatanSemua = 0;

        for (int i = 0; i < layanan.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            long pendapatanLayanan = (long) totalKg * hargaPerKg[i];
            totalPendapatanSemua += pendapatanLayanan;
            System.out.printf("%-15s : %3d kg x Rp%-6d = Rp%,d%n",
                    layanan[i], totalKg, hargaPerKg[i], pendapatanLayanan);
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("Total Pendapatan 6 Hari : Rp%,d%n", totalPendapatanSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] layanan = {
            "Cuci Kering",
            "Cuci Setrika",
            "Setrika Saja",
            "Express"
        };

        int[] hargaPerKg = {
            6000,
            8000,
            5000,
            12000
        };

        String[] hari = {
            "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"
        };

        // Data awal sesuai tabel pada Jobsheet 11 (Tugas 3a)
        int[][] dataBerat = {
            {12, 15, 10, 18, 20, 25},{20, 18, 22, 15, 30, 35}, { 8,  5, 10,  7,  6, 12},{ 3,  6,  2,  5,  8, 10}
        };

        System.out.print("Ingin input ulang data berat cucian secara manual? (y/n): ");
        String jawab = sc.next();
        sc.nextLine(); // bersihkan newline

        if (jawab.equalsIgnoreCase("y")) {
            inputDataBerat(sc, layanan, hari, dataBerat);
        }

        tampilTabelData(layanan, hargaPerKg, hari, dataBerat);
        tampilLayananTertinggi(layanan, dataBerat);

        int idxSibuk = hariTersibuk(dataBerat);
        int totalBeratSibuk = 0;
        for (int i = 0; i < layanan.length; i++) {
            totalBeratSibuk += dataBerat[i][idxSibuk];
        }
        System.out.println("Hari tersibuk: " + hari[idxSibuk] + " (" + totalBeratSibuk + " kg)");

        tampilPendapatan(layanan, hargaPerKg, dataBerat);

        sc.close();
    }
}

