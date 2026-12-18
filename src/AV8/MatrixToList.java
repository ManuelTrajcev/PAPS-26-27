package AV8;

import impl.Graph.AdjacencyListGraph;
import impl.Graph.AdjacencyMatrixGraph;

import java.util.Scanner;

public class MatrixToList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        AdjacencyMatrixGraph<Integer> matrixGraph = new AdjacencyMatrixGraph<>(n);

        for (int i = 0; i < n; i++) {
            int a = scanner.nextInt();
            matrixGraph.addVertex(i, a);
        }

        int m = scanner.nextInt();

        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            matrixGraph.addEdge(u, v);
        }

        System.out.println(matrixGraph);

        AdjacencyListGraph<Integer> listGraph = new AdjacencyListGraph<>();

        for (int i = 0; i < n; i++) {
            listGraph.addVertex(matrixGraph.getVertex(i));
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(matrixGraph.hasEdge(i, j)) {
                    listGraph.addEdge(matrixGraph.getVertex(i), matrixGraph.getVertex(j));
                }
            }
        }

        System.out.println(listGraph);
    }
}
