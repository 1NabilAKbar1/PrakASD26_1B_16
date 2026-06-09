package P15.Praktikum3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

public class ListMahasiswa16 {
    List<Mahasiswa16> mahasiswas = new ArrayList<>();
    
    public void tambah(Mahasiswa16... mahasiswa) {
        mahasiswas.addAll(Arrays.asList(mahasiswa));
    }
    public void hapus(int index) {
        mahasiswas.remove(index);
    }
    public void update(int index, Mahasiswa16 mhs) {
        mahasiswas.set(index, mhs);
    }
    public void tampil() {
        mahasiswas.stream().forEach(mhs -> {
            System.out.println("" + mhs.toString());
        });
    }
    public int binarySearch(String nim) {
        Collections.sort(mahasiswas, Comparator.comparing(m -> m.nim));
        Mahasiswa16 key = new Mahasiswa16(nim, "", "");
        return Collections.binarySearch(mahasiswas, key, Comparator.comparing(m -> m.nim));
    }
    public void sortAscending() {
        Collections.sort(mahasiswas, Comparator.comparing(m -> m.nim));
    }
    public void sortDescending() {
        Collections.sort(mahasiswas, Comparator.comparing((Mahasiswa16 m) -> m.nim).reversed());
    }      

    public static void main(String[] args) {
        ListMahasiswa16 lm = new ListMahasiswa16();
        Mahasiswa16 m = new Mahasiswa16("201234", "Noureen", "021xx1");
        Mahasiswa16 m1 = new Mahasiswa16("201235", "Akhleema", "021xx2");
        Mahasiswa16 m2 = new Mahasiswa16("201236", "Shannum", "021xx3");

        lm.tambah(m, m1, m2);
        lm.tampil();
        lm.update(lm.binarySearch("201235"), new Mahasiswa16("201235", "Akhleema Lela", "021xx2"));
        System.out.println("");
        lm.tampil();
        
        System.out.println("\nSorting Ascending");
        lm.sortAscending();
        lm.tampil();

        System.out.println("\nSorting Descending");
        lm.sortDescending();
        lm.tampil();
    }
}
