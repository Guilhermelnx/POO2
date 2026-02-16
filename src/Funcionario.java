public class Funcionario extends Pessoa {
    private String departamento;

    public Funcionario (String nome, String departamento) {
        super(nome);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}

