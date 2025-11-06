package Estoque;

public class Main {
    public static void main(String[] args) {
        EstoqueLoja estoquePadrao = new EstoqueLoja();
        estoquePadrao.imprimirEstoque();

        System.out.println();

        int[][] lotesTeclado = {
                {50, 10},
                {30, 45},
                {100, 5},
                {20, 25}
        };
        EstoqueLoja estoqueTeclados = new EstoqueLoja("Teclado Mecânico RGB", lotesTeclado);
        estoqueTeclados.imprimirEstoque();

        int limite = 40;
        boolean temCritico = estoqueTeclados.verificarLoteCritico(limite);
        System.out.println("Existe algum lote com vendas acima de " + limite + "? " + temCritico);
    }
}
