public class Funcionario {
    protected String nome;
    protected String cargo;
    protected double salario;

    public Funcionario(String nome, String cargo, double salario) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
    }

    // método base
    public void gerarRelatorio() {
        System.out.println("Funcionário: " + nome + " | Cargo: " + cargo);
    }

    // sobrecarga (mesmo nome, parâmetros diferentes)
    public void gerarRelatorio(boolean detalhado) {
        if (detalhado) {
            System.out.println("Funcionário: " + nome +
                    " | Cargo: " + cargo +
                    " | Salário: R$" + salario);
        } else {
            gerarRelatorio();
        }
    }
}
