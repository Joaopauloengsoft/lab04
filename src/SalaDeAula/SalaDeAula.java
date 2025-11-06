package SalaDeAula;

public class SalaDeAula {
    private String nomeTurma;
    private int[][] notasAlunos;

    public SalaDeAula() {
        this.nomeTurma = "Turma Desconhecida";
        this.notasAlunos = new int[5][3];
    }

    public SalaDeAula(String nomeTurma, int[][] notasAlunos) {
        this.nomeTurma = nomeTurma;
        this.notasAlunos = notasAlunos;
    }

    public void imprimirInformacoes() {
        System.out.println("=== Informações da Turma ===");
        System.out.println("Nome da Turma: " + this.nomeTurma);

        if (this.notasAlunos != null) {
            for (int i = 0; i < this.notasAlunos.length; i++) {
                System.out.print("Aluno " + (i + 1) + ": [ ");
                for (int j = 0; j < this.notasAlunos[i].length; j++) {
                    System.out.print(this.notasAlunos[i][j] + " ");
                }
                System.out.println("]");
            }
        } else {
            System.out.println("Nenhuma nota registrada.");
        }
        System.out.println();
    }

    public boolean verificarNotasAcima(int valorMinimo) {
        for (int i = 0; i < this.notasAlunos.length; i++) {
            for (int j = 0; j < this.notasAlunos[i].length; j++) {
                if (this.notasAlunos[i][j] < valorMinimo) {
                    return false;
                }
            }
        }
        return true;
    }
}