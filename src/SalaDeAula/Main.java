package SalaDeAula;

public class Main {
    public static void main(String[] args) {
        System.out.println(">>> Teste 1: Construtor padrão <<<");
        SalaDeAula turmaPadrao = new SalaDeAula();
        turmaPadrao.imprimirInformacoes();

        System.out.println(">>> Teste 2: Construtor com parâmetros <<<");
        int[][] notasExemplo = {
                {8, 9, 7, 10},
                {6, 7, 6, 8},
                {10, 10, 9, 10}
        };
        SalaDeAula turmaJava = new SalaDeAula("Intensivo de Java", notasExemplo);
        turmaJava.imprimirInformacoes();

        int notaCorte = 6;
        boolean todosAprovados = turmaJava.verificarNotasAcima(notaCorte);
        System.out.println("Todas as notas são maiores ou iguais a " + notaCorte + "? " + todosAprovados);

        int notaCorteAlta = 8;
        boolean todosAprovadosCom8 = turmaJava.verificarNotasAcima(notaCorteAlta);
        System.out.println("Todas as notas são maiores ou iguais a " + notaCorteAlta + "? " + todosAprovadosCom8);
    }
}
