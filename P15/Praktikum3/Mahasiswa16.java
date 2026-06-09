package P15.Praktikum3;

public class Mahasiswa16 {
    String nim;
    String nama;
    String notelp;

    public Mahasiswa16(){
    }
    public Mahasiswa16(String nim, String nama, String notelp) {
        this.nim = nim;
        this.nama= nama;
        this.notelp = notelp;
    }
    @Override
    public String toString(){
        return "Mahasiswa{" +"nim=" + ", nama=" + nama + ", notelp=" +notelp +'}';
    }
}
