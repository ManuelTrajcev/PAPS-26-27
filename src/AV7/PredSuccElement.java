package AV7;

import impl.BinarySearchTree.BNode;
import impl.BinarySearchTree.BinarySearchTree;

import java.util.Scanner;

public class PredSuccElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();
        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            tree.insert(value);
        }

        int t = scanner.nextInt();

        System.out.println("Smaller: " + getSmaller(tree, t));
        System.out.println("Bigger: " + getBigger(tree, t));

    }

    private static int getSmaller(BinarySearchTree<Integer> tree, int t) {
        if (subtreeMin(tree.getRoot()) == t) return -1;
        return smallerRecursive(tree.getRoot(), t);
    }

    private static int smallerRecursive(BNode<Integer> node, int t) {
        if (node == null) return -1;
        if (node.info >= t) return smallerRecursive(node.left, t);
        int right = smallerRecursive(node.right, t);
        return right == -1 ? node.info : right;
    }

    private static int subtreeMin(BNode<Integer> node) {
        while (node.left != null)
            node = node.left;

        return node.info;
    }

    private static int subtreeMax(BNode<Integer> node) {
        while (node.right != null)
            node = node.right;
        return node.info;
    }

    private static int getBigger(BinarySearchTree<Integer> tree, int t) {
        if (subtreeMax(tree.getRoot()) == t) return -1;
        return biggerRecursive(tree.getRoot(), t);
    }

    private static int biggerRecursive(BNode<Integer> node, int t) {
        if (node == null) return -1;
        if (node.info <= t) return biggerRecursive(node.right, t);
        int left = biggerRecursive(node.left, t);
        return left == -1 ? node.info : left;
    }
}
