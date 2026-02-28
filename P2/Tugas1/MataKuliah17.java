package P2.Tugas1;

public class MataKuliah17 {
    String kodeMK;
    String nama;
    int sks;
    int jumlahJam;

    public MataKuliah17() {

    }
    public MataKuliah17(String kodeMK, String nama, int sks, int jumlahJam) {
        this.kodeMK = kodeMK;
        this.nama = nama;
        this.sks = sks;
        this.jumlahJam = jumlahJam;
    }
    
    void tampilkanInformasi() {
        System.out.println("Kode MK    : " +kodeMK);
        System.out.println("Nama MK    : " +nama);
        System.out.println("SKS        : " +sks);
        System.out.println("Jumlah jam : " +jumlahJam);
        System.out.println();
    }

    void ubahSKS(int sksBaru) {
        sks = sksBaru;
        System.out.println("SKS berhasil diubah menjadi: " +sks);
    }

    void tambahJam(int jam) {
        jumlahJam += jam;
        System.out.println("Jumlah jam berhasil ditambah menjadi "+jumlahJam);
    }

    void kurangiJam(int jam) {
        if (jumlahJam >= jam) {
            jumlahJam -= jam;
            System.out.println("Jumlah jam berhasil dikurangi menjadi " +jumlahJam);
        } else {
            System.out.println("Pengurangan tidak dapat dilakakukan, jumlah jam tidak mencukupi.");
        }
    }
}
