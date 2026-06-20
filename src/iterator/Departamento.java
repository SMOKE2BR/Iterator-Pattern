package iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Departamento implements Iterable<Funcionario> {
    private List<Funcionario> funcionarios = new ArrayList<>();

    public void adicionarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
    }

    @Override
    public Iterator<Funcionario> iterator() {
        return funcionarios.iterator();
    }
}
