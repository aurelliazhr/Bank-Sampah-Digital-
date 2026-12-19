package src;

public class RiwayatTransaksiStack {
    private static class Node {
        TransaksiSetoran data;
        Node next;
        Node(TransaksiSetoran data) { this.data = data; }
    }

    private Node top;
    private int size = 0;
    private final int kapasitas;

    public RiwayatTransaksiStack(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    public boolean isEmpty() { return top == null; }
    public boolean isFull() { return size >= kapasitas; }

    public boolean push(TransaksiSetoran data) {
        if (isFull()) return false;
        Node baru = new Node(data);
        baru.next = top;
        top = baru;
        size++;
        return true;
    }

    public TransaksiSetoran pop() {
        if (isEmpty()) return null;
        TransaksiSetoran hasil = top.data;
        top = top.next;
        size--;
        return hasil;
    }

    public TransaksiSetoran peek() {
        return isEmpty() ? null : top.data;
    }

    public void clear() {
        top = null;
        size = 0;
    }
}
