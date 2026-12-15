package src;

import java.util.ArrayList;
import java.util.List;

public class SampahLinkedList {

    private static class Node {
        JenisSampah data;
        Node next;

        Node(JenisSampah data) {
            this.data = data;
        }
    }

    private Node head;

    public void insertDepan(JenisSampah data) {
        Node baru = new Node(data);
        baru.next = head;
        head = baru;
    }

    public void insertBelakang(JenisSampah data) {
        Node baru = new Node(data);

        if (head == null) {
            head = baru;
            return;
        }

        Node curr = head;

        while (curr.next != null) {
            curr = curr.next;
        }

        curr.next = baru;
    }

    public boolean hapus(String kode) {
        if (head == null) {
            return false;
        }

        if (head.data.getKode().equalsIgnoreCase(kode)) {
            head = head.next;
            return true;
        }

        Node curr = head;

        while (curr.next != null
                && !curr.next.data.getKode().equalsIgnoreCase(kode)) {
            curr = curr.next;
        }

        if (curr.next == null) {
            return false;
        }

        curr.next = curr.next.next;
        return true;
    }

    public JenisSampah cari(String kode) {
        Node curr = head;

        while (curr != null) {
            if (curr.data.getKode().equalsIgnoreCase(kode)) {
                return curr.data;
            }

            curr = curr.next;
        }

        return null;
    }

    public void tampil() {
        if (head == null) {
            System.out.println("Katalog jenis sampah masih kosong.");
            return;
        }

        Node curr = head;

        while (curr != null) {
            System.out.println(" - " + curr.data);
            curr = curr.next;
        }
    }

    public List<JenisSampah> toList() {
        List<JenisSampah> list = new ArrayList<>();
        Node curr = head;

        while (curr != null) {
            list.add(curr.data);
            curr = curr.next;
        }

        return list;
    }
}