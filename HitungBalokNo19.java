import java.util.Scanner;

public class HitungBalokNo19 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();
        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p,l);
        System.out.println("Luas persegi panjang adalah " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume balok adalah " + vol);
        int[][] dataBalok = {
            {4, 3, 5},
            {2, 4, 6},
            {5, 5, 2}
        };
        for (int i = 0; i < dataBalok.length; i++) {
            int pb = dataBalok[i][0];
            int lb = dataBalok[i][1];
            int tb = dataBalok[i][2];

            int lpBalok = hitungLuasPermukaanBalok(pb, lb, tb);
            int volBalok = hitungVolume(tb, pb, lb);

            System.out.println("Balok " + (i + 1) + " (" + pb + "x" + lb + "x" + tb + ")"
                + " -> Luas Permukaan: " + lpBalok
                + ", Volume: " + volBalok);
        }
        input.close();
    }
}
