package P14.Praktikum1;

public class BinaryTreeArray16 {
    Mahasiswa16[] dataMahasiswa;
    int idxLast;

    public BinaryTreeArray16() {
        this.dataMahasiswa = new Mahasiswa16[10];
    }

    void populateData(Mahasiswa16 dataMhs[], int idxLast) {
        this.dataMahasiswa = dataMhs;
        this.idxLast = idxLast;
    }

    void traverseInOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                traverseInOrder(2 * idxStart + 1);
                dataMahasiswa[idxStart].tampilkanInformasi();
                traverseInOrder(2 * idxStart + 2);
            }
        }
    }

    public void add(Mahasiswa16 dataBaru) {
        if (dataMahasiswa == null) {
            dataMahasiswa = new Mahasiswa16[100];
            dataMahasiswa[0] = dataBaru;
            idxLast = 0;
        } else {
            idxLast++;
            dataMahasiswa[idxLast] = dataBaru;
        }
    }

    public void traversePreOrder(int idxStart) {
        if (idxStart <= idxLast && dataMahasiswa[idxStart] != null) {

            dataMahasiswa[idxStart].tampilkanInformasi();

            traversePreOrder(2 * idxStart + 1);
            traversePreOrder(2 * idxStart + 2);
        }
    }
}
