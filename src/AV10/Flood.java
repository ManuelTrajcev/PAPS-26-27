package AV10;

import impl.Graph.AdjacencyMatrixGraphWeighted;
import impl.Graph.Edge;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Flood {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        int n = scanner.nextInt();
        int p = scanner.nextInt();
        scanner.nextLine();


        AdjacencyMatrixGraphWeighted<String> graph = new AdjacencyMatrixGraphWeighted<>(m);
        Map<String, Integer> cities = new HashMap<>();

        for (int i = 0; i < m; i++) {
            String city = scanner.nextLine();
            graph.addVertex(i, city);
            cities.put(city, i);
        }

        for (int i = 0; i < n; i++) {
            String[] parts = scanner.nextLine().split(" ");
            String city1 = parts[0];
            String city2 = parts[1];

            int u = cities.get(city1);
            int v = cities.get(city2);
            int w = Integer.parseInt(parts[2]);

            graph.addEdge(u, v, w);
        }

        int[] trees = new int[m];

        for (int i = 0; i < m; i++) {
            trees[i] = i;
        }

        for (int i = 0; i < p; i++) {
            String[] parts = scanner.nextLine().split(" ");
            String city1 = parts[0];
            String city2 = parts[1];

            int u = cities.get(city1);
            int v = cities.get(city2);
            graph.addEdge(u, v, 0);

            int oldTree = trees[v];
            int newTree = trees[u];

            for (int j = 0; j < m; j++) {
                if (trees[j] == oldTree) {
                    trees[j] = newTree;
                }
            }
        }

        List<Edge> edges = graph.adaptedKruskal(trees);

        int sum = 0;
        for (Edge edge : edges) {
            sum += edge.getWeight();
        }

        System.out.println("Number of roads to be rebuilt: " + edges.size());
        System.out.println("Total time to rebuild roads: " + sum);
    }
}
