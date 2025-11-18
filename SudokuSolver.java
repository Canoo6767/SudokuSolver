import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class SudokuSolver {

    private int[][] grid = new int[9][9];

    // -------------------------------------
    // Pedir archivo al usuario
    // -------------------------------------
    public static String pedirArchivo() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Ingresa la ruta del archivo .sdk: ");
        return br.readLine().trim();
    }

    // -------------------------------------
    // Cargar archivo 
    // -------------------------------------
    public void cargarDesdeArchivo(String ruta) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(ruta));
        String linea;

        for (int i = 0; i < 9; i++) {
            linea = br.readLine();
            if (linea == null) throw new IOException("Archivo incompleto.");

            linea = linea.trim();

            if (linea.contains(" ")) {
                // Caso: "0 5 0 0 0 4 0 9 0"
                String[] partes = linea.split("\\s+");
                if (partes.length != 9)
                    throw new IOException("Error en la línea " + (i+1));
                for (int j = 0; j < 9; j++)
                    grid[i][j] = Integer.parseInt(partes[j]);
            } else {
                // Caso: "050000400"
                if (linea.length() != 9)
                    throw new IOException("Error: línea " + (i+1) + " no contiene 9 caracteres.");
                for (int j = 0; j < 9; j++)
                    grid[i][j] = Character.getNumericValue(linea.charAt(j));
            }
        }

        br.close();
    }

    // -------------------------------------
    // Mostrar matriz formateada
    // -------------------------------------
    public void imprimir(String titulo) {
        System.out.println("\n== " + titulo + " ==");
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0)
                System.out.println("+-------+-------+-------+");

            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0) System.out.print("| ");
                System.out.print(grid[i][j] + " ");
            }
            System.out.println("|");
        }
        System.out.println("+-------+-------+-------+");
    }

    // -------------------------------------
    // Verificar si un número es válido
    // -------------------------------------
    private boolean esValido(int fila, int col, int val) {

        // Fila
        for (int j = 0; j < 9; j++)
            if (grid[fila][j] == val) return false;

        // Columna
        for (int i = 0; i < 9; i++)
            if (grid[i][col] == val) return false;

        // Cuadrante 3x3
        int sr = fila - fila % 3;
        int sc = col - col % 3;

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (grid[sr + i][sc + j] == val)
                    return false;

        return true;
    }


    // -------------------------------------
    // Resolver con Backtracking
    // -------------------------------------
    public boolean resolver() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (grid[i][j] == 0) {  // celda vacía

                    for (int val = 1; val <= 9; val++) {
                        if (esValido(i, j, val)) {

                            grid[i][j] = val;

                            if (resolver())
                                return true;

                            grid[i][j] = 0;
                        }
                    }

                    return false; // Ningún número funcionó aquí → backtrack
                }
            }
        }
        return true; // COMPLETADO
    }

    // -------------------------------------
    // MAIN
    // -------------------------------------
    public static void main(String[] args) {
        try {
            SudokuSolver solver = new SudokuSolver();

            String ruta = pedirArchivo();

            solver.cargarDesdeArchivo(ruta);

            solver.imprimir("Sudoku cargado");

            if (solver.resolver()) {
                solver.imprimir("Solución");
            } else {
                System.out.println("El sudoku NO tiene solución válida.");
            }

            System.out.println("\nPrograma finalizado.");
        
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
