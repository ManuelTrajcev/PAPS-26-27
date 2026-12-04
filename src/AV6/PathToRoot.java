package AV6;

import impl.Tree.BNode;
import impl.Tree.BTree;

public class PathToRoot {
    public static void main(String[] args) {
        BTree<Integer> tree = new BTree<>(1);
        BNode<Integer> node2 = tree.addChild(tree.root, BNode.LEFT, 2);
        BNode<Integer> node3 = tree.addChild(tree.root, BNode.RIGHT, 3);
        BNode<Integer> node4 = tree.addChild(node2, BNode.LEFT, 4);
        BNode<Integer> node5 = tree.addChild(node2, BNode.RIGHT, 5);
        BNode<Integer> node6 = tree.addChild(node3, BNode.LEFT, 6);
        BNode<Integer> node7 = tree.addChild(node3, BNode.RIGHT, 7);
        BNode<Integer> node8 = tree.addChild(node4, BNode.LEFT, 8);
        BNode<Integer> node9 = tree.addChild(node8, BNode.LEFT, 9);
        printPathToRoot(node9); // Output: 9 -> 8 -> 4 -> 2 -> 1
        printPathToRoot(node6); // Output: 6 -> 3 -> 1
    }

    public static void printPathToRoot(BNode<Integer> node) {
        while (node != null) {
            System.out.print(node.value + " ");
            node = node.parent;
        }
        System.out.println("");
    }
}
