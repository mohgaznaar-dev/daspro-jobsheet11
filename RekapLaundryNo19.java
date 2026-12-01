 import java.util.Scanner;
public class rekapLaundryNo19 {
    public static void inputKonfigurasiLayanan(Scanner sc, String[] layanan, int[] hargaPerKg) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Masukkan harga per kg untuk \"" + layanan[i] + "\": ");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine(); 
        }
    }
    public static void inputDataBerat(Scanner sc, String[] layanan, String[] hari, int[][] data) {
        System.out.println("\n=== INPUT DATA BERAT CUCIAN (KG) ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Layanan: " + layanan[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    public static void tampilTabelData(String[] layanan, int[] hargaPerKg, String[] hari, int[][] data) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-18s %-12s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf(" %-10s", h);
        }
        System.out.printf(" %-10s%n", "Total(kg)");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-18s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < hari.length; j++) {
                System.out.printf(" %-10d", data[i][j]);
            }
            System.out.printf(" %-10d%n", totalPerLayanan(data, i));
        }
    }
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
    public static void tampilPendapatan(String[] layanan, int[] hargaPerKg, int[][] data, int jumlahHari) {
        System.out.println("\n=== REKAP PENDAPATAN LAUNDRY ===");
        long totalPendapatanSemua = 0;
        for (int i = 0; i < layanan.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            long pendapatanLayanan = (long) totalKg * hargaPerKg[i];
            totalPendapatanSemua += pendapatanLayanan;
            System.out.printf("%-18s : %3d kg x Rp%-6d = Rp%,d%n",
                    layanan[i], totalKg, hargaPerKg[i], pendapatanLayanan);
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("Total Pendapatan (%d hari) : Rp%,d%n", jumlahHari, totalPendapatanSemua);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine(); 
        String[] layanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        String[] hari = new String[jumlahHari];
        int[][] dataBerat = new int[jumlahLayanan][jumlahHari];
        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }
        inputKonfigurasiLayanan(sc, layanan, hargaPerKg);
        inputDataBerat(sc, layanan, hari, dataBerat);
        tampilTabelData(layanan, hargaPerKg, hari, dataBerat);
        tampilLayananTertinggi(layanan, dataBerat);
        int idxSibuk = hariTersibuk(dataBerat);
        int totalBeratSibuk = 0;
        for (int i = 0; i < jumlahLayanan; i++) {
            totalBeratSibuk += dataBerat[i][idxSibuk];
        }
        System.out.println("Hari tersibuk: " + hari[idxSibuk] + " (" + totalBeratSibuk + " kg)");
        tampilPendapatan(layanan, hargaPerKg, dataBerat, jumlahHari);
        sc.close();
    }
}