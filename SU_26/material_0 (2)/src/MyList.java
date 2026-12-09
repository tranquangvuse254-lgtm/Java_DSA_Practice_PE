/* This program contains 2 parts: (1) and (2)
   YOUR TASK IS TO COMPLETE THE PART  (2)  ONLY
 */
//(1)==============================================================
import java.util.*;
import java.io.*;

public class MyList {

    Node head, tail;

    MyList() {
        head = tail = null;
    }

    boolean isEmpty() {
        return (head == null);
    }

    void clear() {
        head = tail = null;
    }

    void fvisit(Node p, RandomAccessFile f) throws Exception {
        if (p != null) {
            f.writeBytes(p.info + " ");
        }
    }

    void ftraverse(RandomAccessFile f) throws Exception {
        Node p = head;
        while (p != null) {
            fvisit(p, f); // You will use this statement to write information of the node p to the file
            p = p.next;
        }
        f.writeBytes("\r\n");
    }

    void loadData(int k) { //do not edit this function
        String[] a = Lib.readLineToStrArray("data.txt", k);
        int[] b = Lib.readLineToIntArray("data.txt", k + 1);
        int[] c = Lib.readLineToIntArray("data.txt", k + 2);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            addLast(a[i], b[i], c[i]);
        }
    }

//===========================================================================
//(2)===YOU CAN EDIT OR EVEN ADD NEW FUNCTIONS IN THE FOLLOWING PART========
//===========================================================================
/* 
   Khong su dung tieng Viet co dau de viet ghi chu.
   Neu dung khi chay truc tiep se bao loi va nhan 0 diem
     */
    void addLast(String xPond, int xSize, int xState) {
        //You should write here appropriate statements to complete this function.
        if (xPond.charAt(0) == 'A') {
            return;

        }
        Carp carp = new Carp(xPond, xSize, xState);

        if (isEmpty()) {
            head = tail = new Node(carp);
        } else {
            Node node = new Node(carp);
            tail.next = node;
            tail = node;
        }
    }

    //You do not need to edit this function. Your task is to complete the addLast function above only.
    void f1() throws Exception {
        clear();
        loadData(1);
        String fname = "f1.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        f.close();
    }

//==================================================================
    void f2() throws Exception {
        clear();
        loadData(5);
        String fname = "f2.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        Carp x, y, z;
        x = new Carp("X", 1, 2);
        y = new Carp("Y", 2, 3);
        z = new Carp("Z", 3, 4);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/

        insertPos(1, new Node(x));
        insertPos(2, new Node(y));
        insertPos(size() - 1, new Node(z));

        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void insertPos(int pos, Node x) {

        Node p = head;

        for (int i = 0; i < pos - 1; i++) {
            // while(pos > 1){ pos--;  ...
            p = p.next;
        }

        Node q = new Node(x.info, p.next);
        p.next = q;
    }

    int size() {
        int count = 0;
        Node node = head;

        while (node != null) {
            count++;
            node = node.next;
        }
        return count;
    }

//==================================================================
    void f3() throws Exception {
        clear();
        loadData(9);
        String fname = "f3.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/

        findFirstMax();

        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void findFirstMax() {
        Node max = head;
        Node node = head;
        while (node != null) {

            if (node.info.state > max.info.state) {
                max.info = node.info;
            }
            node = node.next;
        }
        max.info.size = 77;
    }

//==================================================================
    void f4() throws Exception {
        clear();
        loadData(13);
        String fname = "f4.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverse(f);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/
        
        reversePosition2Node();

        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void reversePosition2Node() {
        Node node = head;
        Node p = null, q = null;

        // Tìm D và K
        while (node != null) {
            if (node.info.pond.charAt(0) == 'D') {
                p = node;
            }
            if (node.info.pond.charAt(0) == 'K') {
                q = node;
            }
            node = node.next;
        }

        if (p == null || q == null) {
            return;
        }

        reverse(p, q);
    }

    void reverse(Node p, Node q) {
        Node before = null;
        Node curr = p;
        Node after = q.next;

        while (curr != after) {
            Node next = curr.next;
            curr.next = before;
            before = curr;
            curr = next;
        }

        if (p == head) {
            head = before;
        } else {
            Node t = head;
            while (t.next != p) {
                t = t.next;
            }
            t.next = before;
        }

        p.next = after;

        if (q == tail) {
            tail = p;
        }
    }

}
