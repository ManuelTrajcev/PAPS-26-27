package AV9;

import impl.Graph.AdjacencyListGraphWeighted;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class PlumbingVertex {
    public int id;
    public int value;

    public PlumbingVertex(int id, int value) {
        this.id = id;
        this.value = value;
    }
}

public class Plumbing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();

        AdjacencyListGraphWeighted<PlumbingVertex> graph = new AdjacencyListGraphWeighted<>();
        Map<Integer, PlumbingVertex> vertexMap = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String indexFrom = parts[0];
            String valueFrom = parts[1];

            PlumbingVertex vertexFrom = new PlumbingVertex(Integer.parseInt(indexFrom), Integer.parseInt(valueFrom));

            vertexMap.put(vertexFrom.id, vertexFrom);

            graph.addVertex(vertexFrom);
        }

        int m = scanner.nextInt();
        scanner.nextLine();


        for (int i = 0; i < m; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String indexFrom = parts[0];
            String indexTo = parts[1];
            int distance = Integer.parseInt(parts[2]);


            PlumbingVertex vertexFrom = vertexMap.get(Integer.parseInt(indexFrom));
            PlumbingVertex vertexTo = vertexMap.get(Integer.parseInt(indexTo));


            graph.addEdge(vertexFrom, vertexTo, distance);
        }

        int p = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < p; i++) {
            int id1 = scanner.nextInt();
            int id2 = scanner.nextInt();
            int factor = scanner.nextInt();

            PlumbingVertex vertex1 = vertexMap.get(id1);
            PlumbingVertex vertex2 = vertexMap.get(id2);
            graph.addEdge(vertex1, vertex2, graph.getNeighbors(vertex1).get(vertex2) * factor);
        }

        PlumbingVertex startVertex = vertexMap.get(0);

        Map<PlumbingVertex, Integer> distances = graph.shortestPath(startVertex);

        for (int i = 1; i < n; i++) {           // го прескокнуваме привот (0) vertex, бидејќи е дистрибуциски јазол
            PlumbingVertex vertex = vertexMap.get(i);

            if (vertex.value >= startVertex.value - distances.get(vertex)) {
                System.out.println(vertex.id);
            }
        }
    }
}
