package sistemaacademico;

public class Coordenador extends Professor {
    public Coordenador(String nome, String cpf, int siape, String senha) {
        super(nome, cpf, siape, senha);
    }

    @Override
    public String getCargo() {
        return "Coordenador";
    }

    @Override
    public boolean podeVerRelatorioGeral() {
        return true;
    }
}
