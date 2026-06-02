package P14.Praktikum1;

public class Mahasiswa16 {
    String nim;
    String nama;
    String kelas;
    double ipk;

    public Mahasiswa16() {
    }
    public Mahasiswa16(String nim, String nama, String kelas, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
        this.ipk = ipk; 
    }
    public void tampilkanInformasi() {
        System.out.println("NIM: " +this.nim + " " +
            "Nama: " +this.nama +" " +
            "Kelas: " +this.kelas +" " +
            "IPK: " +this.ipk
        );
    }
}
