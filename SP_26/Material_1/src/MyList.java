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
    void addLast(String xTailor, int xColor, int xType) {
        //You should write here appropriate statements to complete this function.

        if (xTailor.charAt(0) == 'A') {
            return;
        }
        Cape cape = new Cape(xTailor, xColor, xType);

        if (isEmpty()) {
            head = tail = new Node(cape);
        } else {
            Node node = new Node(cape);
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
        Cape x, y, z;
        x = new Cape("X", 1, 2);
        y = new Cape("Y", 2, 3);
        z = new Cape("Z", 3, 4);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/

        insertPos(1, new Node(x));
        insertPos(2, new Node(y));
        insertPos(4, new Node(z));

        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void insertPos(int pos, Node x) {
        Node p = head;
        while (pos > 1) {
            pos--;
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

        while (p != null) {
            if (p.next == tail) {
                int temp = p.info.type;
                p.info.type = tail.info.type;
                tail.info.type = temp;
            }
            p = p.next;
        }

        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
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

        Node p = head;
        int count = 0;
        while (p != null && p.info.tailor.charAt(0) != 'K') {
            count++;
            p = p.next;
        }

        sortByFor(count);
//
//    Node p = head;
//
//    // Find first node having tailor = K
//    while (p != null && p.info.tailor.charAt(0) != 'K') {
//        p = p.next;
//    }
//
//    if (p == null) return;
//
//    // Find the first of 5 nodes before p
//    Node first = head;
//    Node start = null;
//
//    while (first != null) {
//        Node temp = first;
//        int count = 0;
//
//        while (temp != null && temp != p && count < 5) {
//            temp = temp.next;
//            count++;
//        }
//
//        if (temp == p && count == 5) {
//            start = first;
//            break;
//        }
//
//        first = first.next;
//    }
//
//    if (start == null) return;
//
//    // Bubble Sort 5 nodes by type
//    for (int i = 0; i < 4; i++) {
//        Node a = start;
//
//        for (int j = 0; j < 4 - i; j++) {
//            Node b = a.next;
//
//            if (a.info.type > b.info.type) {
//                swap(a, b);
//            }
//
//            a = a.next;
//        }
//    }
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void swap(Node p, Node q) {
        if (p == null || q == null) {
            return;
        }

        Cape temp = p.info;
        p.info = q.info;
        q.info = temp;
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

    public void sortByFor(int n) {
        int start = Math.max(0, n - 5);

        for (int i = start; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                Node pi = getNode(i);
                Node pj = getNode(j);
                if (pi.info.type > pj.info.type) {
                    Cape temp = pi.info;
                    pi.info = pj.info;
                    pj.info = temp;
                }
            }
        }
    }

}
