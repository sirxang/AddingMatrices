import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input dimensions of the matrices
        System.out.println("Enter the number of rows for the matrices:");
        int rows = scanner.nextInt();
        System.out.println("Enter the number of columns for the matrices:");
        int cols = scanner.nextInt();

        // Input first matrix
        System.out.println("Enter elements of the first matrix:");
        int[][] matrix1 = readMatrix(scanner, rows, cols);

        // Input second matrix
        System.out.println("Enter elements of the second matrix:");
        int[][] matrix2 = readMatrix(scanner, rows, cols);

        // Check compatibility and perform addition
        if (matrix1.length != matrix2.length || matrix1[0].length != matrix2[0].length) {
            System.out.println("Error: Matrices are not compatible for addition.");
        } else {
            int[][] result = addMatrices(matrix1, matrix2);
            System.out.println("Resultant Matrix:");
            System.out.println(matrixToString(result));
        }

        scanner.close();
    }

    // Method to read a matrix from the user
    private static int[][] readMatrix(Scanner scanner, int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }
        return matrix;
    }

    // Method to add two matrices
    private static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length;
        int cols = matrix1[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }

    // Method to convert a matrix to a string
    private static String matrixToString(int[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (int[] row : matrix) {
            for (int value : row) {
                sb.append(value).append(" ");
            }
            sb.append("\n"); // Move to the next line for each row
        }
        return sb.toString();
    }
}