package AV7;

import impl.BinarySearchTree.BNode;
import impl.BinarySearchTree.BinarySearchTree;

import java.util.Scanner;

public class KthLargestElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();

        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            tree.insert(value);
        }

        System.out.println(kthLargestElement(tree, k));
    }

    private static int kthLargestElement(BinarySearchTree<Integer> tree, int k) {
        return kthLargestElementRecursive(tree.getRoot(), k);
    }

    private static int kthLargestElementRecursive(BNode<Integer> root, int k) {
        return 0;
    }
}
