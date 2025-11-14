public class TesteHeranca {
    public static void main(String[] args) {

        Pessoa p = new Pessoa("Lucas", "111.222.333-44", 32);

        Funcionario f = new Funcionario("Maria", "555.666.777-88", 30, 2500.0, "Analista");

        Gerente g = new Gerente("João", "999.888.777-66", 42, 6000.0, "Gerente Senior", "TI");

        System.out.println("\n=== Dados da Pessoa ===");
        p.exibirDadosBasicos();

        System.out.println("\n=== Dados do Funcionário ===");
        f.exibirDadosBasicos();

        System.out.println("Salário anual do Funcionário: " + f.calcularSalarioAnual());

        System.out.println("\n=== Dados do Gerente ===");
        g.exibirDadosBasicos();

        System.out.println("Salário anual do Gerente: " + g.calcularSalarioAnual());
    }
}
