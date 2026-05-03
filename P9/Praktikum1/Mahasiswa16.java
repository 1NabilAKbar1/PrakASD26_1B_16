package P9.Praktikum1;

public class Mahasiswa16 {
    String nim, nama, kelas;
    int nilai;

    Mahasiswa16(String nama, String nim, String kelas) {
        this.nama = nama;
        this.nim = nim;
        this.kelas = kelas;
        nilai = -1;
    }
    void tugasDinilai(int nilai) {
        this.nilai = nilai;
    }
}
