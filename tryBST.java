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
   
