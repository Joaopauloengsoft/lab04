package Cinema;

public class Main {
    public static void main(String[] args) {
        Cinema cinemaPadrao = new Cinema();
        cinemaPadrao.imprimirAssentos();

        System.out.println();

        boolean[][] assentosSala1 = {
                {true, true, false, false, true},
                {false, false, false, false, false},
                {true, true, true, true, true}
        };
        Cinema cinemaMultiplex = new Cinema("Multiplex Sala 1", assentosSala1);
        cinemaMultiplex.imprimirAssentos();

        int fileiraParaVerificar = 3;
        int limite = 4;
        boolean estaLotada = cinemaMultiplex.verificarLotacaoFileira(fileiraParaVerificar, limite);
        System.out.println("A fileira " + fileiraParaVerificar + " tem mais de " + limite + " ocupantes? " + estaLotada);
    }
}