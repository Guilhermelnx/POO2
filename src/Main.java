
public class Main {
    public static void main(String[] args) {
        System.out.println("----- testando pessoa ----"); //
        Pessoa pess = new Pessoa("Guilherme Campos");
        System.out.println("Nome: " + pess.getNome());

        System.out.println("\n ---- Testando funcionario ---- ");
        Funcionario func = new Funcionario("Ana Luiza", "Financeiro");
        System.out.println("Nome: " + func.getNome());
        System.out.println("Departamento: " + func.getDepartamento());

        System.out.println("\n ------ testando Professor -----");
        Professor pro = new Professor("Amilton", "Turma A", 123839);
        System.out.println("Nome: " + pro.getNome());
        System.out.println("Nome: " + pro.getTurma());
        System.out.println("Nome: " + pro.getMatricula());


        }
    }