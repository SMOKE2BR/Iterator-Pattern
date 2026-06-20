package iterator;

public class Main {
    static void main(String[] args) {
        Departamento departamento = new Departamento();

        departamento.adicionarFuncionario(new Funcionario("Vinícius", true));
        departamento.adicionarFuncionario(new Funcionario("Maria", false));
        departamento.adicionarFuncionario(new Funcionario("João", true));

        Relatorio relatorio = new Relatorio();

        System.out.println("Total de funcionários: " + relatorio.contarTotalFuncionarios(departamento));
        System.out.println("Funcionários ativos: " + relatorio.contarFuncionariosAtivos(departamento));
    }
}
