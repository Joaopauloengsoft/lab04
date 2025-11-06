package MatrizNumerica;

public class MatrizNumerica {
    private String nomeMatriz;
    private int[][] matrizNumeros;

    public MatrizNumerica() {
        this.nomeMatriz = "Matriz Desconhecida";
        this.matrizNumeros = new int[3][3];
    }

    public MatrizNumerica(String nomeMatriz, int[][] matrizNumeros) {
        this.nomeMatriz = nomeMatriz;
        this.matrizNumeros = matrizNumeros;
    }

    public void imprimirMatriz() {
        System.out.println("Matriz: " + this.nomeMatriz);
        for (int i = 0; i < this.matrizNumeros.length; i++) {
            for (int j = 0; j < this.matrizNumeros[i].length; j++) {
                System.out.print(this.matrizNumeros[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean verificarDiagonal(int valorMinimo) {
        for (int i = 0; i < this.matrizNumeros.length; i++) {
            if (i < this.matrizNumeros[i].length) {
                if (this.matrizNumeros[i][i] <= valorMinimo) {
                    return false;
                }
            }
        }
        return true;
    }
}
