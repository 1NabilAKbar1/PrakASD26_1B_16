package P1;
public class Percobaan4 {
    static int hitungPendapatan(int aglonema, int keladi, int alocasia, int mawar) {
        int hargaAglonema = 75000;
        int hargaKeladi = 50000;
        int hargaAlocasia = 60000;
        int hargaMawar = 10000;

        return (aglonema * hargaAglonema) +
                (keladi * hargaKeladi) +
                (alocasia * hargaAlocasia) +
                (mawar * hargaMawar);
    }

    static void tampilStatus(String namaCabang, int pendapatan) {
        System.out.println(namaCabang + " : Rp" + pendapatan);

        if (pendapatan > 1500000) {
            System.out.println("Status : Sangat Baik");
        } else {
            System.out.println("Status : Perlu Evaluasi");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int rg1 = hitungPendapatan(10, 5, 15, 7);
        int rg2 = hitungPendapatan(6, 11, 9, 12);
        int rg3 = hitungPendapatan(2, 10, 10, 5);
        int rg4 = hitungPendapatan(5, 7, 12, 9);

        tampilStatus("RoyalGarden 1", rg1);
        tampilStatus("RoyalGarden 2", rg2);
        tampilStatus("RoyalGarden 3", rg3);
        tampilStatus("RoyalGarden 4", rg4);
    }
}
