package src;

import java.util.ArrayList;
import java.util.List;

public class AntreanSetoranQueue {
    private static class Node {
        Nasabah data;
        Node next;
        Node(Nasabah data) { this.data = data; }
    }

    private Node front, rear;
    private int size = 0;
    private final int kapasitas;

    public AntreanSetoranQueue(int kapasitas) {
        this.kapasitas = kapasitas;
    }

    public boolean isEmpty() { return front == null; }
    public boolean isFull() { return size >= kapasitas; }

    public boolean enqueue(Nasabah data) {
        if (isFull()) return false;
        Node baru = new Node(data);
        if (rear == null) {
            front = rear = baru;
        } else {
            rear.next = baru;
            rear = baru;
        }
        size++;
        return true;
    }

    public Nasabah dequeue() {
        if (isEmpty()) return null;
        Nasabah hasil = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return hasil;
    }

    public Nasabah peek() {
        return isEmpty() ? null : front.data;
    }

    public void clear() {
        front = rear = null;
        size = 0;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Antrean setoran kosong.");
            return;
        }
        int no = 1;
        Node curr = front;
        while (curr != null) {
            System.out.println(" " + (no++) + ". " + curr.data);
            curr = curr.next;
        }
    }

    public List<Nasabah> toList() {
        List<Nasabah> list = new ArrayList<>();
        Node curr = front;
        while (curr != null) {
            list.add(curr.data);
            curr = curr.next;
        }
        return list;
    }
}
