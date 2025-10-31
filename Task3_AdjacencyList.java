import java.util.*;

public class Task3_AdjacencyList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = Integer.parseInt(scanner.nextLine());

        String[] vertices = new String[v];
        System.out.print("Enter list of vertices: ");
        String[] input = scanner.nextLine().split(" ");
        for (int i = 0; i < v; i++) {
            vertices[i] = input[i];
        }

        Map<String, List<String>> adjList = new HashMap<>();
        for (int i = 0; i < v; i++) {
            System.out.println("Enter neighbors of " + vertices[i] + " (space-separated):");
            String[] neighbors = scanner.nextLine().split(" ");
            adjList.put(vertices[i], Arrays.asList(neighbors));
        }

        System.out.println("\nAdjacency List:");
        for (String vertex : vertices) {
            System.out.print(vertex + ": ");
            List<String> list = adjList.get(vertex);
            for (String neighbor : list) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}
