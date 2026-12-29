package AV9;

import impl.Graph.AdjacencyListGraphWeighted;

import java.util.Map;
import java.util.Scanner;

public class CityPaths {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();

        AdjacencyListGraphWeighted<String> graph = new AdjacencyListGraphWeighted<>();

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String city1 = parts[0];
            String city2 = parts[1];
            int distance = Integer.parseInt(parts[2]);
            graph.addEdge(city1, city2, distance);
        }

        String startCity = scanner.nextLine();
        String endCity = scanner.nextLine();

        Map<String, Integer> distances = graph.shortestPath(startCity);

        System.out.println(distances.get(endCity));
    }
}
