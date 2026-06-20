package iterator;

public class Funcionario {
    private String nome;
    private boolean ativo;

    public Funcionario(String nome, boolean ativo) {
        this.nome = nome;
        this.ativo = ativo;
    }

    public String getNome() { return nome; }
    public boolean isAtivo() { return ativo; }
}
