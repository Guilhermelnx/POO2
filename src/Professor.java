public class Professor extends Pessoa {
    private String turma;
    private int matricula;

    public Professor(String nome, String turma, int matricula) {
        super(nome);
        this.turma = turma;
        this.matricula = matricula;
    }

    public String getTurma() {
        return turma;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }
}
