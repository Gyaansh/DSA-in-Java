public class BuildTree {
    
       public static void main(String[] args) {
        int[] preorder = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        BinaryTree.Node root = BinaryTree.buildTree(preorder);
        // System.out.println(root.data);
        // BinaryTree.preorder(root); 
        // BinaryTree.inorder(root);
        // BinaryTree.postorder(root);
        // BinaryTree.levelOrder(root);
        // System.out.println(BinaryTree.height(root));
        // System.out.println(BinaryTree.count(root));
        // System.out.println(BinaryTree.sum(root));
        BinaryTree.diameter(root);
        System.out.println(BinaryTree.diameter);
    }
}
