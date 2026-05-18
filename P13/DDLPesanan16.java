package P13;

public class DDLPesanan16 {
    NodePesanan16 head, tail;
    
    public boolean isEmpty() {
        return head == null;
    }
    public void addLastPesanan(Pesanan16 pesanan) {
        NodePesanan16 newNode = new NodePesanan16(pesanan, tail, null);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }
    public void sorting() {
        if (head == null) {
            return;
        }
        boolean tukar;
        do {
            tukar = false;
            NodePesanan16 temp = head;
            while (temp.next != null) {
                if (temp.pesanan.namaPesanan.compareToIgnoreCase(temp.next.pesanan.namaPesanan) > 0) {
                    Pesanan16 tmp = temp.pesanan;
                    temp.pesanan = temp.next.pesanan;
                    temp.next.pesanan = tmp;

                    tukar = true;
                }
                temp = temp.next;
            }
        } while (tukar);
    }
    public void printPesanan() {
       if (isEmpty()) {
            System.out.println("Belum ada pesanan");
            return;
       }
       sorting();
       NodePesanan16 temp = head;
       int total = 0;
       System.out.println("=================================");
        System.out.println("LAPORAN PESANAN (URUT NAMA PESANAN)");
        System.out.println("=================================");
       while (temp != null) {
            System.out.println(temp.pesanan.kodePesanan +" | " +temp.pesanan.namaPesanan +" | " +temp.pesanan.harga);
            total = total + temp.pesanan.harga;
            temp = temp.next;
       }
       System.out.println("Total Pendapatan: " +total);
    }
}
