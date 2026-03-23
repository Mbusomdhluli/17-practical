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

   
   
