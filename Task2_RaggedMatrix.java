import java.util.Scanner;

public class Task2_RaggedMatrix {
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

        int[][] raggedMatrix = new int[v][];
        for (int i = 0; i < v; i++) {
            System.out.println("How many edges are associated with " + vertices[i] + ": ");
            int numEdges = Integer.parseInt(scanner.nextLine());

            raggedMatrix[i] = new int[numEdges];
            System.out.println("Enter adjacent vertices to " + vertices[i] + ":");
            String[] adj = scanner.nextLine().split(" ");
            for (int j = 0; j < numEdges; j++) {
                raggedMatrix[i][j] = indexOf(vertices, adj[j]);
            }
        }

        System.out.println("\nAdjacency Matrix (Ragged Array):");
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < raggedMatrix[i].length; j++) {
                System.out.print(raggedMatrix[i][j] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }

    public static int indexOf(String[] vertices, String vertex) {
        for (int i = 0; i < vertices.length; i++) {
            if (vertices[i].equals(vertex)) return i;
        }
        return -1;
    }
}
