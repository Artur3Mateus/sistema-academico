package sistemaacademico;

public class Professor extends Pessoa implements Autenticavel {
    private int siape;
    private String senha;

    public Professor(String nome, String cpf, int siape, String senha) {
        super(nome, cpf);
        this.siape = siape;
        this.senha = senha;
    }

    public int getSiape() {
        return siape;
    }

    public void setSiape(int siape) {
        this.siape = siape;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public boolean login(int siape, String senha) {
        return this.siape == siape && this.senha.equals(senha);
    }

    public String getCargo() {
        return "Professor";
    }

    public boolean podeVerRelatorioGeral() {
        return false;
    }
}
