package MatrizNumerica;

public class Main {
    public static void main(String[] args) {
        MatrizNumerica matrizPadrao = new MatrizNumerica();
        matrizPadrao.imprimirMatriz();
        System.out.println();

        int[][] dados = {
                {10, 2, 5},
                {4, 15, 6},
                {7, 8, 20}
        };
        MatrizNumerica minhaMatriz = new MatrizNumerica("Matriz Exemplo", dados);
        minhaMatriz.imprimirMatriz();

        int minimo = 8;
        System.out.println("Diagonal principal maior que " + minimo + "? " + minhaMatriz.verificarDiagonal(minimo));
    }
}