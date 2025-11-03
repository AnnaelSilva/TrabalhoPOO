public class Desenvolvedor extends Funcionario {
    private String linguagemPrincipal;

    public Desenvolvedor(String nome, double salario, String linguagemPrincipal) {
        super(nome, "Desenvolvedor", salario);
        this.linguagemPrincipal = linguagemPrincipal;
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("Desenvolvedor: " + nome +
                " | Linguagem principal: " + linguagemPrincipal);
    }
}
