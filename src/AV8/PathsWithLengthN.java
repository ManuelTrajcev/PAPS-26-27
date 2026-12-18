package AV8;

import impl.Graph.AdjacencyListGraph;

import java.util.Scanner;

public class PathsWithLengthN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine(); // consume the remaining newline after reading n
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();

        for (int i = 0; i < n; i++) {
            String[] pair = scanner.nextLine().split(" ");

            graph.addEdge(pair[0], pair[1]);
        }

        String startVertex = scanner.nextLine();
        int lengthN = scanner.nextInt();

        graph.pathsOfLengthN(startVertex, lengthN);
    }
}
