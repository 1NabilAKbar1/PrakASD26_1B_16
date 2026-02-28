package P2.Tugas1;

public class MataKuliahMain17 {
    public static void main(String[] args) {
        MataKuliah17 mk1 = new MataKuliah17();
        mk1.kodeMK = "ASD_TI";
        mk1.nama = "Algoritma & Struktur Data";
        mk1.sks = 2;
        mk1.jumlahJam = 3;

        MataKuliah17 mk2 = new MataKuliah17("BD_TI", "Basis Data", 3, 2);

        System.out.println("=== Data Mata Kuliah 1 ===" );
        mk1.tampilkanInformasi();

        System.out.println("=== Data Mata Kuliah 2 ===");
        mk2.tampilkanInformasi();

        mk1.ubahSKS(3);
        mk1.tambahJam(5);
        mk1.kurangiJam(2);
        mk1.tampilkanInformasi();

        mk2.ubahSKS(2);
        mk2.tambahJam(7);
        mk2.kurangiJam(6);
        mk2.tampilkanInformasi();

    }
}
