import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

import org.w3c.dom.Node;

public class TopView {
    static class Info {
        BinaryTree.Node node;
        int hrD; // Horizontal distance from root

        Info(BinaryTree.Node node, int hrD) {
            this.node = node;
            this.hrD = hrD;
        }
    }

    static void findTopView(BinaryTree.Node root) {
        HashMap<Integer, Integer> map = new HashMap<>(); // (horizontal distance, node.data) bcz 2 node.data can be same
        Queue<Info> q = new LinkedList<>();
        int max, min;
        min = max = 0;

        q.add(new Info(root, 0));
        map.put(0, root.data);

        while (!q.isEmpty()) {
            Info curr = q.remove();
            if (!(map.containsKey(curr.hrD))) {// does not exist in map
                map.put(curr.hrD, curr.node.data);
                max = Math.max(max, curr.hrD);
                min = Math.min(min, curr.hrD);
            }
            if (curr.node.left != null)
                q.add(new Info(curr.node.left, curr.hrD - 1));
            if (curr.node.right != null)
                q.add(new Info(curr.node.right, curr.hrD + 1));

        }
        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i) + " ");
        }
    }

    public static void main(String[] args) {
        BinaryTree.Node root = new BinaryTree.Node(1);

        root.left = new BinaryTree.Node(2);
        root.right = new BinaryTree.Node(3);

        root.left.right = new BinaryTree.Node(4);

        root.left.right.right = new BinaryTree.Node(5);

        root.left.right.right.right = new BinaryTree.Node(6);

        findTopView(root);
    }
}
