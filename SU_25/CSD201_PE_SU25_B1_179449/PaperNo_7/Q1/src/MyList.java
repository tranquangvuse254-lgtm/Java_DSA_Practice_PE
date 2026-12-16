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
    void addLast(String xPlace, int xSong, int xWing) {
        //You should write here appropriate statements to complete this function.
        if (xPlace.charAt(0) == 'A') {
            return;
        }

        Canary canary = new Canary(xPlace, xSong, xWing);
        Node p = head;
        if (isEmpty()) {
            head = tail = new Node(canary);
        } else {
            Node q = new Node(canary);
            tail.next = q;
            tail = q;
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
        Canary x, y, z;
        x = new Canary("X", 1, 2);
        y = new Canary("Y", 2, 3);
        z = new Canary("Z", 3, 4);
        //------------------------------------------------------------------------------------
        /*You must keep statements pre-given in this function.
       Your task is to insert statements here, just after this comment,
       to complete the question in the exam paper.*/

        insertPos(2, new Node(x));
        insertPos(5, new Node(y));
        insertPos(6, new Node(z));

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
        while (p != null && p.info.place.charAt(0) != 'E') {
            p = p.next;
        }
        deleteHaveCondition(p);
        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    // wing q < wing 2
    void deleteHaveCondition(Node q) {

        if (q == null) {
            return;
        }

        Node pre = null;
        Node p = head;
        while (p != null) {
            if (p.info.wing < q.info.wing) {

                if (pre == null) {
                    head = head.next;
                    if (head == null) {
                        tail = null;
                        return;
                    }

                } else {
                    pre.next = p.next;
                }

                if (p == tail) {
                    tail = pre;
                }
                p = p.next;
            } else {
                pre = p;
                p = p.next;
            }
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

        Node node = head;
        Node p = null, q = null;

        while (node != null) {
            if (node.info.place.charAt(0) == 'E' && p == null) {
                p = node;
            }
            if (node.info.place.charAt(0) == 'K' && q == null) {
                q = node;
            }
            node = node.next;
        }

        if (p == null || q == null) {
            return;
        }

        sortFromTo(p, q);

        //------------------------------------------------------------------------------------
        ftraverse(f);
        f.close();
    }

    void sortFromTo(Node p, Node q) {
        for (Node i = p; i != q.next; i = i.next) {
            for (Node j = i.next; j != q.next; j = j.next) {
                if (i.info.wing > j.info.wing) {
                    Canary temp = i.info;
                    i.info = j.info;
                    j.info = temp;
                }
            }
        }
    }

}
