package P11.Tugas;

public class QueueLL16 {
    NodeMahasiswa16 front;
    NodeMahasiswa16 rear;
    int size;
    int max;

    public QueueLL16(int max) {
        this.max = max;
    }
    public boolean isEmpty() {
        return front == null;
    }
    public boolean isFull() {
        return size == max;
    }
    public void clear() {
        front = rear = null;
        size = 0;
        System.out.println("Antrian berhasil dikosongkan");
    }
    public void enqueue(Mahasiswa16 data) {
        if (isFull()) {
            System.out.println("Antrian penuh");
            return;
        }
        NodeMahasiswa16 newNode = new NodeMahasiswa16(data, null);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
        System.out.println(data.nama + " berhasil masuk antrian");
    }
    public void dequeue() {

        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }

        System.out.println("Mahasiswa dipanggil:");
        front.data.tampilkanInformasi();

        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;
    }
    public void peekFront() {

        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Antrian terdepan:");
            front.data.tampilkanInformasi();
        }
    }
    public void peekRear() {

        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {
            System.out.println("Antrian paling belakang:");
            rear.data.tampilkanInformasi();
        }
    }
    public void printQueue() {

        if (isEmpty()) {
            System.out.println("Antrian kosong");
        } else {

            NodeMahasiswa16 temp = front;

            System.out.println("Isi Antrian:");

            while (temp != null) {

                temp.data.tampilkanInformasi();
                System.out.println("----------------");

                temp = temp.next;
            }
        }
    }
    public void jumlahAntrian() {
        System.out.println("Jumlah mahasiswa mengantre: " + size);
    }
}

