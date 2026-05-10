package P11.Tugas;

public class Mahasiswa16 {
    String nim;
    String nama;
    String kelas;

    public Mahasiswa16 (String nim, String nama, String kelas) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
    }
    void tampilkanInformasi() {
        System.out.println(nama + "\t " + nim + "\t " + kelas);
    }
}
