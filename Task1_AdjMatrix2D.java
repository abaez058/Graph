import java.util.Scanner;

public class Task1_AdjMatrix2D {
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

        int[][] adjMatrix = new int[v][v];
        System.out.println("Enter 1 for Yes and 0 for No");

        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print("Is there an edge from " + vertices[i] + " to " + vertices[j] + "? ");
                adjMatrix[i][j] = Integer.parseInt(scanner.nextLine());
            }
        }

        System.out.println("\nAdjacency Matrix (2D Array):");
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}
