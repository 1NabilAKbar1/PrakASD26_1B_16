package P6.Tugas;

public class Dosen {
    String kode;
    String nama;
    boolean jenisKelamin;
    int usia;

    Dosen(String kd, String name, boolean jk, int age) {
       kode = kd;
       nama = name;
       jenisKelamin = jk;
       usia = age;
    }
    void tampil() {
        System.out.println("Kode: " + kode);
        System.out.println("NIM: " + nama);
        System.out.println("Jenis Kelamin: " + (jenisKelamin ? "Laki-Laki" : "Perempuan"));
        System.out.println("Usia: " + usia);
        System.out.println("-----------------------------");
    }
}
