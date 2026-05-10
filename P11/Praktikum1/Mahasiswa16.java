package P11.Praktikum1;

public class Mahasiswa16 {
    String nim;
    String nama;
    String kelas;
    double ipk;

    public Mahasiswa16 (String nim, String nama, String kelas, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
        this.ipk = ipk;
    }
    void tampilkanInformasi() {
        System.out.println(nama + "\t " + nim + "\t " + kelas + "\t " + ipk);
    }
}
