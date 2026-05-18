package P13;

public class NodeAntrian16 {
    int nomorAntrian;
    Pembeli16 pembeli;
    NodeAntrian16 prev;
    NodeAntrian16 next;

    public NodeAntrian16(int nomorAntrian, Pembeli16 pembeli, NodeAntrian16 prev, NodeAntrian16 next) {
        this.nomorAntrian = nomorAntrian;
        this.pembeli = pembeli;
        this.prev = prev;
        this.next = next;
    }
}
