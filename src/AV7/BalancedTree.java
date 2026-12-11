package AV7;

import impl.BinarySearchTree.BNode;
import impl.BinarySearchTree.BinarySearchTree;

import java.util.Scanner;

public class BalancedTree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        BinarySearchTree<Integer> tree = new BinarySearchTree<>();

        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
//            tree.insert(value);           // order of insertion is IMPORTANT if we are not balancing the tree after each insertion
            tree.insertAndBalance(value);   // insert and balance after each insertion, order of insertion is NOT IMPORTANT
        }

        if (isBalanced(tree)) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }

    private static boolean isBalanced(BinarySearchTree<Integer> tree) {
        return isBalancedRecursive(tree.getRoot());
    }

    private static boolean isBalancedRecursive(BNode<Integer> node) {
        if (node == null) {
            return true;
        }

        int leftHeight = getHeight(node.left);
        int rightHeight = getHeight(node.right);

        if (Math.abs(leftHeight - rightHeight) > 1) {
            return false;
        }

        return isBalancedRecursive(node.left) && isBalancedRecursive(node.right);
    }

    private static int getHeight(BNode<Integer> node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }
}
