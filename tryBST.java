//Start binary search tree project
import java.util.*
 class node {
  int key ;
  Node left. right ;
  Note(int value){
    key = value; 
    left = right = null;
  }
}
// insertion in BST
  class BST{
    Node root;
   
   Node insert(Node node, int value) {
        if (node == null) return new Node(value);

        if (value < node.key)
            node.left = insert(node.left, value);
        else
            node.right = insert(node.right, value);

        return node;
    } 
   void insert(int value) {
        root = insert(root, value);
    }
   // commit
   // balancing BST
   // middle  method
   void buildBalanced(int start, int end) {
    if (start > end ) return ;
     int mid = (start + end) / 2;
        insert(mid);

        buildBalanced(start, mid - 1);
        buildBalanced(mid + 1, end);
    }
// validity of Bst checking
  boolean isBST(Node  node ,int min int  max ) {
   if (node == null) return true;
   if (node.key <= min || node.key >= max)
            return false;
   return isBST(node.left, min, node.key) &&
          isBST(node.right, max, node.key);
    }

    boolean isBST() {
        return isBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
   // commit
   
   // Deleting the node
    Node delete(Node node, int value) {
        if (node == null) return null;

        if (value < node.key)
            node.left = delete(node.left, value);
        else if (value > node.key)
            node.right = delete(node.right, value);
        else {
         // finding the node 
         if (node.left == null ) return node.right;
         if (node.right == null) return node.left;

         
            Node temp = findMin(node.right);
            node.key = temp.key;
            node.right = delete(node.right, temp.key);
        }
        return node;
    }

    Node findMin(Node node) {
        while (node.left != null)
            node = node.left;
        return node;
    }
    
    void removeEvens() {
        for (int i = 2; i <= MAX; i += 2) {
            root = delete(root, i);
        }
    }

    static int MAX; // max value
}

public class tryBST {

    static double average(long[] arr) {
        long sum = 0;
        for (long x : arr) sum += x;
        return (double) sum / arr.length;
    }

    static double stdDev(long[] arr, double avg) {
        double sum = 0;
        for (long x : arr)
            sum += Math.pow(x - avg, 2);

        return Math.sqrt(sum / arr.length);
    }

    public static void main(String[] args) {

        int n = 15; 
        int max = (int)Math.pow(2, n) - 1;
        BST.MAX = max
         int runs = 30;

        long[] insertTimes = new long[runs];
        long[] deleteTimes = new long[runs];

        for (int i = 0; i < runs; i++) {

            BST tree = new BST();
            //  Populate timing
            long startInsert = System.currentTimeMillis();
            tree.buildBalanced(1, max);
            long endInsert = System.currentTimeMillis();

            insertTimes[i] = endInsert - startInsert;

            // Checking BST
            if (!tree.isBST()) {
                System.out.println("Error: Not a BST!");
                return;
            }
            // Delete evens timing
            long startDelete = System.currentTimeMillis();
            tree.removeEvens();
            long endDelete = System.currentTimeMillis();

            deleteTimes[i] = endDelete - startDelete;
        }
         // CALCULATIONS
        double avgInsert = average(insertTimes);
        double stdInsert = stdDev(insertTimes, avgInsert);

        double avgDelete = average(deleteTimes);
        double stdDelete = stdDev(deleteTimes, avgDelete);

        // OUTPUT TABLE
        System.out.println("\n===== RESULTS =====");
        System.out.println("Keys: " + max);

        System.out.println("\nPopulate Tree:");
        System.out.println("Average Time = " + avgInsert + " ms");
        System.out.println("Std Deviation = " + stdInsert);

        System.out.println("\nRemove Evens:");
        System.out.println("Average Time = " + avgDelete + " ms");
        System.out.println("Std Deviation = " + stdDelete);
    }
 // Last commit for binary search 
         


   
   
