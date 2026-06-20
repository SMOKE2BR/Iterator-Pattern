package iterator;

public class Relatorio {

    public int contarFuncionariosAtivos(Departamento departamento) {
        int count = 0;
        for (Funcionario f : departamento) {
            if (f.isAtivo()) {
                count++;
            }
        }
        return count;
    }

    public int contarTotalFuncionarios(Departamento departamento) {
        int count = 0;
        for (Funcionario f : departamento) {
            count++;
        }
        return count;
    }
}
