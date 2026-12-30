package sistemaacademico;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Aluno extends Pessoa implements Avaliavel {
    private final List<Double> notas = new ArrayList<>();
    private int matricula;

    public Aluno(String nome, String cpf, int matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void addNotas(double nota) {
        if (!(nota >= 0 && nota <= 10)) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 10.");
        }
        notas.add(nota);
    }

    public void addNotas(double[] varias) {
        for (double n : varias) {
            addNotas(n);
        }
    }

    public List<Double> getNotas() {
        return Collections.unmodifiableList(notas);
    }

    @Override
    public double getMedia() {
        if (notas.isEmpty()) {
            return 0;
        }
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.size();
    }
}
