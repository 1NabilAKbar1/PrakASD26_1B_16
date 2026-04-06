package P6.Tugas;

public class DataDosen {
    Dosen[] dataDosen = new Dosen[10];
    int idx;

    void tambahData(Dosen dsn){
        if (idx < dataDosen.length) {
            dataDosen[idx] = dsn;
            idx++;
        } else {
            System.out.println("Data penuh");
        }
    }
    void tampil(){
        for (int i = 0; i < idx; i++) {
            dataDosen[i].tampil();
        }
    }
    void SortingASC(){
        for (int i = 0; i < idx - 1; i++) {
            for (int j = 1; j < idx - i; j++) {
                if (dataDosen[j].usia < dataDosen[j-1].usia) {
                    Dosen tmp = dataDosen[j];
                    dataDosen[j] = dataDosen [j-1];
                    dataDosen[j-1] = tmp;
                }
            }
        }
    }
    void SortingDESC(){
        for (int i = 0; i < idx - 1; i++) {
            int idxmin = i;
            for (int j = i+1; j < idx; j++) {
                if (dataDosen[j].usia > dataDosen[idxmin].usia) {
                    idxmin = j;
                }
            }
            Dosen tmp = dataDosen[idxmin];
            dataDosen[idxmin] = dataDosen[i];
            dataDosen[i] = tmp;
        }
    }
}
