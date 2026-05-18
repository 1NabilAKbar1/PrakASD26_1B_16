package P13;

public class DDLAntrian16 {
    NodeAntrian16 head, tail;
    
    public boolean isEmpty() {
        return head == null;
    }
    public void addLastAntrian(int nomor, Pembeli16 pembeli) {
        NodeAntrian16 ndInput = new NodeAntrian16(nomor, pembeli, tail, null);
        if (isEmpty()) {
            head = tail = ndInput;
        } else {
            tail.next = ndInput;
            ndInput.prev = tail;
            tail = ndInput;
        }
    }
    public NodeAntrian16 removeFirst() {
        if (isEmpty()) {
            return null;
        } 
        NodeAntrian16 temp = head;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        return temp;
    }
    public void print() {
        if (isEmpty()) {
            System.out.println("Antrian kosong");
            return;
        }
        NodeAntrian16 temp = head;
        System.out.println("=================================");
        System.out.println("DAFTAR ANTRIAN PEMBELI");
        System.out.println("=================================");
        while (temp != null) {
            System.out.println("No: " +temp.nomorAntrian + " | Nama: " +temp.pembeli.namaPembeli +" | HP: " +temp.pembeli.noHP);
            temp = temp.next;
        }
    }
}
