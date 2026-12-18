package AV8;

import impl.Graph.AdjacencyListGraph;

import java.util.Scanner;

public class Maze {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        scanner.nextLine();

        char[][] maze = new char[n][m];
        String start = "";
        String end = "";
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            for (int j = 0; j < m; j++) {
                maze[i][j] = line.charAt(j);

                if (maze[i][j] != '#') {
                    if (maze[i][j] == 'S') {
                        start = i + "," + j;
                    } else if (maze[i][j] == 'E') {
                        end = i + "," + j;
                    }
                    graph.addVertex(i + "," + j);

                    if (i > 0 && maze[i - 1][j] != '#') {
                        graph.addEdge(i + "," + j, (i - 1) + "," + j);
                    }

                    if (j > 0 && maze[i][j - 1] != '#') {
                        graph.addEdge(i + "," + j, i + "," + (j - 1));
                    }
                }
            }
        }

        graph.findPath(start, end);

//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < m; j++) {
//                System.out.print(maze[i][j]);
//            }
//            System.out.println();
//        }
    }
}
