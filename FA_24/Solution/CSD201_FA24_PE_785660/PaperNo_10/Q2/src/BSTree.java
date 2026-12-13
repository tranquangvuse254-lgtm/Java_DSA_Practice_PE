/* This program contains 2 parts: (1) and (2)
   YOUR TASK IS TO COMPLETE THE PART  (2)  ONLY
 */
//(1)==============================================================
import java.io.*;
import java.util.*;

public class BSTree {
   Node root;
   BSTree() {root=null;}
   boolean isEmpty() {
       return(root==null);
      }
   void clear() {
       root=null;
      }
   void visit(Node p) {
      System.out.print("p.info: ");
      if(p != null) System.out.println(p.info + " ");
     }
   void fvisit(Node p, RandomAccessFile f) throws Exception {
      if(p != null) f.writeBytes(p.info + " ");
     }
   void breadth(Node p, RandomAccessFile f) throws Exception {
     if(p==null) return;
     Queue q = new Queue();
     q.enqueue(p);Node r;
     while(!q.isEmpty()) {
        r = q.dequeue();
        fvisit(r,f);
        if(r.left!=null) q.enqueue(r.left);
        if(r.right!=null) q.enqueue(r.right);
       }
    }
   void preOrder(Node p, RandomAccessFile f) throws Exception {
      if(p==null) return;
      fvisit(p,f);
      preOrder(p.left,f);
      preOrder(p.right,f);
     }
   void inOrder(Node p, RandomAccessFile f) throws Exception {
      if(p==null) return;
      inOrder(p.left,f);
      fvisit(p,f);
      inOrder(p.right,f);
     }
   void postOrder(Node p, RandomAccessFile f) throws Exception {
      if(p==null) return;
      postOrder(p.left,f);
      postOrder(p.right,f);
      fvisit(p,f);
     }

   void loadData(int k) { //do not edit this function
      String [] a = Lib.readLineToStrArray("data.txt", k);
      int [] b = Lib.readLineToIntArray("data.txt", k+1);
      int [] c = Lib.readLineToIntArray("data.txt", k+2);
      int n = a.length;
      for(int i=0;i<n;i++) insert(a[i],b[i],c[i]);
     }

//===========================================================================
//(2)===YOU CAN EDIT OR EVEN ADD NEW FUNCTIONS IN THE FOLLOWING PART========
//===========================================================================
  void insert(String xOwner, int xHorn, int xColor) {
    // Kiểm tra nếu ký tự đầu của xOwner là 'B' thì không làm gì cả
    if(xOwner.charAt(0) == 'B') return;
    
    // Tạo node mới với thông tin Cala
    Node node = new Node(new Cala(xOwner, xHorn, xColor));
    
    // Nếu cây rỗng thì node mới là root
    if(root == null) {
        root = node;
        return;
    }
    
    Node p = root;
    Node parent = null;
    
    // Tìm vị trí để chèn node mới
    while(p != null) {
        parent = p;
        if(xHorn < p.info.horn) {
            p = p.left;
        } else if(xHorn > p.info.horn) {
            p = p.right;
        } else {
            return; // Nếu horn đã tồn tại thì không chèn
        }
    }
    
    // Chèn node mới vào vị trí thích hợp
    if(xHorn < parent.info.horn) {
        parent.left = node;
    } else {
        parent.right = node;
    }
}

//Do not edit this function. Your task is to complete insert function above only.
  void f1() throws Exception {
    clear();
    loadData(1);
    String fname = "f1.txt";
    File g123 = new File(fname);
    if(g123.exists()) g123.delete();
    RandomAccessFile  f = new RandomAccessFile(fname, "rw"); 
    breadth(root,f);
    f.writeBytes("\r\n");
    inOrder(root,f);
    f.writeBytes("\r\n");
    f.close();
   }  
  
//=============================================================
 void f2() throws Exception {
    clear();
    loadData(5);
    String fname = "f2.txt";
    File g123 = new File(fname);
    if(g123.exists()) g123.delete();
    RandomAccessFile  f = new RandomAccessFile(fname, "rw"); 
    breadth(root,f);
    f.writeBytes("\r\n");
    
    // Thêm phương thức breadth2 để hiển thị các node có con phải
    breadth2(root,f);
    
    f.writeBytes("\r\n");
    f.close();
   }  

// Phương thức breadth2 chỉ hiển thị các node có con phải
void breadth2(Node p, RandomAccessFile f) throws Exception {
    if(p == null) return;
    Queue q = new Queue();
    q.enqueue(p);
    Node r;
    while(!q.isEmpty()) {
        r = q.dequeue();
        if(r.right != null) {
            fvisit(r,f);
        }
        if(r.left != null) q.enqueue(r.left);
        if(r.right != null) q.enqueue(r.right);
    }
}

//=============================================================
  void f3() throws Exception {
    clear();
    loadData(9);
    String fname = "f3.txt";
    File g123 = new File(fname);
    if(g123.exists()) g123.delete();
    RandomAccessFile f = new RandomAccessFile(fname, "rw"); 
    breadth(root,f);
    f.writeBytes("\r\n");
    
    // Tìm node thứ 7 và cha của nó
    Node p = null, fa = null;
    Queue q = new Queue();
    q.enqueue(root);
    int count = 0;
    
    // Duyệt cây theo chiều rộng để tìm node thứ 7
    while(!q.isEmpty()) {
        Node r = q.dequeue();
        count++;
        
        // Nếu là node thứ 7, lưu lại node đó
        if(count == 7) {
            p = r;
            break;
        }
        
        if(r.left != null) {
            q.enqueue(r.left);
        }
        if(r.right != null) {
            q.enqueue(r.right);
        }
    }
    
    // Tìm cha của node p
    if(p != null) {
        fa = getParent(root, p);
    }
    
    // Ghi thông tin của node cha
    if(fa != null) {
        f.writeBytes(fa.info + "\r\n");
    }
    
    // Xóa node p bằng cách copy
    if(p != null) {
        deleteByCopy(p);
    }
    
    breadth(root,f);
    f.writeBytes("\r\n");
    f.close();
}

void deleteByCopy(Node p) {
    if(p == null) return;
    Node f = null, q = root;
    // Tìm node cần xóa và cha của nó
    while(q != null) {
        if(q.info.horn == p.info.horn) break;
        f = q;
        if(p.info.horn < q.info.horn) q = q.left;
        else q = q.right;
    }
    // p không có con
    if(q.left == null && q.right == null) {
        if(f == null) root = null;
        else if(f.left == q) f.left = null;
        else f.right = null;
    }
    // p có con phải
    else if(q.left == null) {
        if(f == null) root = q.right;
        else if(f.left == q) f.left = q.right;
        else f.right = q.right;
    }
    // p có con trái
    else if(q.right == null) {
        if(f == null) root = q.left;
        else if(f.left == q) f.left = q.left;
        else f.right = q.left;
    }
    // p có cả 2 con
    else {
        Node rp = q.right;
        Node frp = q;
        while(rp.left != null) {
            frp = rp;
            rp = rp.left;
        }
        q.info = rp.info;
        if(frp == q) frp.right = rp.right;
        else frp.left = rp.right;
    }
}

//=============================================================
 void f4() throws Exception {
    clear();
    loadData(13);
    String fname = "f4.txt";
    File g123 = new File(fname);
    if(g123.exists()) g123.delete();
    RandomAccessFile f = new RandomAccessFile(fname, "rw"); 
    breadth(root,f);
    f.writeBytes("\r\n");
    
    // Tìm node thứ 2 có con trái trong duyệt tiền thứ tự
    Node p = findNode();
    
    // Thực hiện xoay phải tại node p
    rotateRight(p);
    
    breadth(root,f);
    f.writeBytes("\r\n");
    f.close();
}

Node findNode() {
    int count = 0;
    return preOrderFind(root, count);
}

Node preOrderFind(Node p, int count) {
    if(p == null) return null;
    if(p.left != null) count++;
    if(count == 2) return p;
    Node leftResult = preOrderFind(p.left, count);
    if(leftResult != null) return leftResult;
    return preOrderFind(p.right, count);
}

void rotateRight(Node p) {
    if(p == null || p.left == null) return;
    Node parent = getParent(root, p);
    Node q = p.left;
    p.left = q.right;
    q.right = p;
    if(parent == null) root = q;
    else if(parent.left == p) parent.left = q;
    else parent.right = q;
}

Node getParent(Node root, Node p) {
    if(root == null || p == root) return null;
    if(root.left == p || root.right == p) return root;
    Node left = getParent(root.left, p);
    if(left != null) return left;
    return getParent(root.right, p);
}

 }
