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
    void addLast(String xTower, int xSound, int xType) {
        //You should write here appropriate statements to complete this function.

        if (xTower.charAt(0) == 'B') {
            return;
        }

        Drum drum = new Drum(xTower, xSound, xType);

        if (isEmpty()) {
            head = tail = new Node(drum);
        } else {
            Node node = new Node(drum);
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
        Drum x, y;
        x = new Drum("X", 1, 2);
        y = new Drum("Y", 3, 4);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/

        insertPos(3, new Node(x));
        insertPos(5, new Node(y));
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void insertPos(int pos, Node x) {
        Node p = head;

        for (int i = 1; i < pos - 1; i++) {
            p = p.next;
        }
        Node q = new Node(x.info, p.next);
        p.next = q;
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

        Node p = head;
        Node maxSound = head;
        while (p != null) {
            if (p.info.sound > maxSound.info.sound && p != tail) {
                maxSound = p;
            }
            p = p.next;
        }

        deleteAfter(maxSound);

        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void deleteAfter(Node p) {
        if (p == null || p.next == null) {
            return;
        }
        Node q = p.next;
        p.next = q.next;
        if (q == tail) {
            tail = p;
        }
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

        sortByFor(4);

        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    public int size() {
        Node p = head;
        int c = 0;
        while (p != null) {
            c++;
            p = p.next;
        }
        return c;
    }

    public Node getNode(int k) {
        int c = 0;
        Node p = head;
        while (p != null && c < k) {
            p = p.next;
            c++;
        }
        return p;
    }

    void sortByFor(int n) {
        for (int i = size() - n; i < size() - 1; i++) {
            for (int j = i + 1; j < size(); j++) {
                Node pi = getNode(i);
                Node pj = getNode(j);
                if (pi.info.sound < pj.info.sound) {
                    Drum temp = pi.info;
                    pi.info = pj.info;
                    pj.info = temp;
                }

            }
        }
    }
}
