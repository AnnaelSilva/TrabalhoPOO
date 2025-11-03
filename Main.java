import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Desenvolvedor("Carlos Silva", 6500, "Java"));
        funcionarios.add(new Desenvolvedor("Maria Souza", 7200, "Python"));
        funcionarios.add(new Gerente("João Pereira", 12000, "TI"));

        System.out.println("=== Relatórios Gerais ===");
        for (Funcionario f : funcionarios) {
            f.gerarRelatorio(); // polimorfismo em ação
        }

        System.out.println("\n=== Relatórios Detalhados ===");
        for (Funcionario f : funcionarios) {
            f.gerarRelatorio(true); // sobrecarga da superclasse
        }
    }
}
