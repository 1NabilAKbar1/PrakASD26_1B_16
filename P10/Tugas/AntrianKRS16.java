package P10.Tugas;

public class AntrianKRS16 {
    Mahasiswa16[] data;
    int front;
    int rear;
    int size;
    int max;
    int sudahKRS;
    int totalMhs = 30;
    
    public AntrianKRS16(int max) {
        this.max = max;
        data = new Mahasiswa16[max];
        front = 0;
        rear = -1;
        size = 0;
        sudahKRS = 0;
    }
    public boolean isEmpty() {
        return size == 0;
    }
     public boolean isFull() {
        return size == max;
    }
     public void clear() {
        front = 0;
        rear = -1;
        size = 0;
        System.out.println("Antrian dikosongkan");
    }
    public void tambahAntrian(Mahasiswa16 mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh");
            return;
        }

        rear = (rear + 1) % max;
        data[rear] = mhs;
        size++;

        System.out.println(mhs.nama + " masuk antrian");
    }
    public void panggilAntrian() {
        if (size < 2) {
            System.out.println("Antrian kurang dari 2 mahasiswa");
            return;
        }

        System.out.println("Mahasiswa dipanggil:");

        for (int i = 0; i < 2; i++) {
            Mahasiswa16 mhs = data[front];
            mhs.tampilkanData();

            front = (front + 1) % max;
            size--;
            sudahKRS++;
        }
    }
     public void tampilSemua() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }

        System.out.println("Daftar Antrian:");

        for (int i = 0; i < size; i++) {
            int indeks = (front + i) % max;
            System.out.print((i + 1) + ". ");
            data[indeks].tampilkanData();
        }
    }
    public void lihat2Terdepan() {
        if (size < 2) {
            System.out.println("Antrian kurang dari 2");
            return;
        }

        System.out.println("2 Antrian Terdepan:");

        data[front].tampilkanData();

        int kedua = (front + 1) % max;
        data[kedua].tampilkanData();
    }
    public void lihatAkhir() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Antrian paling akhir:");
            data[rear].tampilkanData();
        }
    }
    public int jumlahAntrian() {
        return size;
    }

    public int jumlahSudahKRS() {
        return sudahKRS;
    }

    public int jumlahBelumKRS() {
        return totalMhs - sudahKRS;
    }
}
