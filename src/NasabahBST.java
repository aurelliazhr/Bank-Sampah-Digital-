package src;

import java.util.ArrayList;
import java.util.List;

public class NasabahBST {
    private static class Node {
        Nasabah data;
        Node left, right;
        Node(Nasabah data) { this.data = data; }
    }

    private Node root;

    public void insert(Nasabah data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node curr, Nasabah data) {
        if (curr == null) return new Node(data);
        if (data.getNoRekening() < curr.data.getNoRekening()) {
            curr.left = insertRec(curr.left, data);
        } else if (data.getNoRekening() > curr.data.getNoRekening()) {
            curr.right = insertRec(curr.right, data);
        }
        return curr;
    }

    public Nasabah search(int noRekening) {
        return searchRec(root, noRekening);
    }

    private Nasabah searchRec(Node curr, int noRekening) {
        if (curr == null) return null;
        if (curr.data.getNoRekening() == noRekening) return curr.data;
        return noRekening < curr.data.getNoRekening()
                ? searchRec(curr.left, noRekening)
                : searchRec(curr.right, noRekening);
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node curr) {
        if (curr != null) {
            inorderRec(curr.left);
            System.out.println("  " + curr.data);
            inorderRec(curr.right);
        }
    }

    public void preorder() {
        preorderRec(root);
    }

    private void preorderRec(Node curr) {
        if (curr != null) {
            System.out.println("  " + curr.data);
            preorderRec(curr.left);
            preorderRec(curr.right);
        }
    }

    public void postorder() {
        postorderRec(root);
    }

    private void postorderRec(Node curr) {
        if (curr != null) {
            postorderRec(curr.left);
            postorderRec(curr.right);
            System.out.println("  " + curr.data);
        }
    }

    public Nasabah min() {
        if (root == null) return null;
        Node curr = root;
        while (curr.left != null) curr = curr.left;
        return curr.data;
    }

    public Nasabah max() {
        if (root == null) return null;
        Node curr = root;
        while (curr.right != null) curr = curr.right;
        return curr.data;
    }

    public List<Nasabah> toSortedList() {
        List<Nasabah> list = new ArrayList<>();
        collectInorder(root, list);
        return list;
    }

    private void collectInorder(Node curr, List<Nasabah> list) {
        if (curr != null) {
            collectInorder(curr.left, list);
            list.add(curr.data);
            collectInorder(curr.right, list);
        }
    }
}
