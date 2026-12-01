import java.util.Scanner;
public class TabungKerucutNo19 {
    public static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }
    public static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }
    public static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }
    public static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU PERHITUNGAN TABUNG & KERUCUT ===");
            System.out.println("1. Hitung Luas Lingkaran");
            System.out.println("2. Hitung Volume Tabung");
            System.out.println("3. Hitung Luas Permukaan Tabung");
            System.out.println("4. Hitung Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-4): ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r1 = sc.nextDouble();
                    System.out.printf("Luas Lingkaran = %.4f%n", luasLingkaran(r1));
                    break;
                case 2:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r2 = sc.nextDouble();
                    System.out.print("Masukkan tinggi (t): ");
                    double t2 = sc.nextDouble();
                    System.out.printf("Volume Tabung = %.4f%n", volumeTabung(r2, t2));
                    break;
                case 3:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r3 = sc.nextDouble();
                    System.out.print("Masukkan tinggi (t): ");
                    double t3 = sc.nextDouble();
                    System.out.printf("Luas Permukaan Tabung = %.4f%n", luasPermukaanTabung(r3, t3));
                    break;
                case 4:
                    System.out.print("Masukkan jari-jari (r): ");
                    double r4 = sc.nextDouble();
                    System.out.print("Masukkan tinggi (t): ");
                    double t4 = sc.nextDouble();
                    System.out.printf("Volume Kerucut = %.4f%n", volumeKerucut(r4, t4));
                    break;
                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Silakan pilih 0 sampai 4.");
            }
        } while (pilihan != 0);
        sc.close();
    }
}