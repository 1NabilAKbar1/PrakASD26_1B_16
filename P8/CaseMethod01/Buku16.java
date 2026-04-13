package P8.CaseMethod01;

public class Buku16 {
    String kodeBuku;
    String judul;
    int tahunTerbit;

    Buku16(String kode, String jdl, int tahun){
        kodeBuku = kode;
        judul = jdl;
        tahunTerbit = tahun;
    }
    void tampilBuku() {
        System.out.println(kodeBuku + " | " +judul + " | " + tahunTerbit);
        
    }
}
