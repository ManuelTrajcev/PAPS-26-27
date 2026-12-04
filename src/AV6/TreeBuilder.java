package AV6;

import impl.Tree.SLLTree;
import impl.Tree.Tree;

import java.util.HashMap;
import java.util.Scanner;

public class TreeBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        String root = scanner.nextLine();

        SLLTree<String> tree = new SLLTree<>();
        HashMap<String, Tree.Node<String>> nodeMap = new HashMap<>();

        tree.makeRoot(root);
        nodeMap.put(root, tree.getRoot());

        for (int i = 0; i < n - 1; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");

            String parentKey = parts[0];
            String childKey = parts[1];

            Tree.Node<String> parentNode = nodeMap.get(parentKey);
            Tree.Node<String> childNode = tree.addChild(parentNode, childKey);      //Add in tree

            nodeMap.put(childKey, childNode);       //Add in map
        }

        tree.printTree();
    }
}
