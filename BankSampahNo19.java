import java.util.Scanner;

public class BankSampahNo19 {
    public static double[] inputSetoran(Scanner sc, int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    public static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DAFTAR BERAT SETORAN NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d (indeks %d): %.2f kg%n", (i + 1), i, setoran[i]);
        }
    }
    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }
    public static double hitungSaldo(double beratKg, double hargaPerKg) {
        return beratKg * hargaPerKg;
    }
    public static int nasabahTerbanyak(double[] setoran) {
        int idxTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbesar]) {
                idxTerbesar = i;
            }
        }
        return idxTerbesar;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double HARGA_PER_KG = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            sc.close();
            return;
        }
        double[] dataSetoran = inputSetoran(sc, n);
        tampilSetoran(dataSetoran);

        System.out.println("\n=== SALDO SETIAP NASABAH (Rp3.000 / kg) ===");
        double totalSaldo = 0;
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            totalSaldo += saldo;
            System.out.printf("Nasabah ke-%d: Rp%,.0f%n", (i + 1), saldo);
        }

        double totalBerat = totalSetoran(dataSetoran);
        int idxMax = nasabahTerbanyak(dataSetoran);
        double saldoMax = hitungSaldo(dataSetoran[idxMax], HARGA_PER_KG);

        System.out.println("\n=== RINGKASAN BANK SAMPAH ===");
        System.out.printf("Total berat setoran seluruh nasabah : %.2f kg%n", totalBerat);
        System.out.printf("Total saldo seluruh nasabah         : Rp%,.0f%n", totalSaldo);
        System.out.printf("Setoran terbesar (indeks %d)        : Nasabah ke-%d (%.2f kg | Saldo: Rp%,.0f)%n",idxMax, (idxMax + 1), dataSetoran[idxMax], saldoMax);
        sc.close();
    }
}
