public class SubTree {

    static boolean isIdentical(BinaryTree.Node root, BinaryTree.Node subRoot){
        if(root == null && subRoot == null){
            return true;
        }else if(root == null || subRoot == null || root.data != subRoot.data){
            return false;
        }

        if(!isIdentical(root.left, subRoot.left))
            return false;
        if(!isIdentical(root.right, subRoot.right))
            return false;
        
        return true;

    }
    static boolean isSubtree(BinaryTree.Node root, BinaryTree.Node subRoot){
        if(root == null){
            return false;
        }
        if(root.data == subRoot.data){
            if(isIdentical(root,subRoot)){
                return true;
            }
        }
        
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }
    public static void main(String[] args) {
        //Main tree
        BinaryTree.Node root = new BinaryTree.Node(1);

        root.left = new BinaryTree.Node(2);
        root.right = new BinaryTree.Node(3);

        root.left.left = new BinaryTree.Node(4);
        root.left.right = new BinaryTree.Node(5);

        root.right.left = new BinaryTree.Node(6);
        root.right.right = new BinaryTree.Node(7);

        //Sub tree
        BinaryTree.Node subRoot = new BinaryTree.Node(2);

        subRoot.left = new BinaryTree.Node(4);
        subRoot.right = new BinaryTree.Node(5);

        System.out.println(isSubtree(root, subRoot));
    }
}
