package sistemaacademico;

import java.util.ArrayList;
import java.util.List;

public class Secretaria {
    private final Entrada entrada;
    private final List<Pessoa> pessoas = new ArrayList<>();

    public Secretaria(Entrada entrada) {
        this.entrada = entrada;
    }

    public void cadastrarAluno() {
        String nome = entrada.textoObrigatorio("Digite o nome do aluno");
        String cpf = entrada.textoObrigatorio("Digite o CPF do aluno");
        String email = entrada.texto("Digite o e-mail do aluno (opcional)");
        int matricula = entrada.inteiroPositivo("Qual será a matrícula?");

        if (buscarAluno(matricula) != null) {
            System.out.println("Já existe um aluno com essa matrícula.");
            return;
        }

        Aluno aluno = new Aluno(nome, cpf, matricula);
        aluno.setEmail(email);
        pessoas.add(aluno);
        System.out.println("Aluno cadastrado com sucesso!");
    }

    public void cadastrarProfessor() {
        String nome = entrada.textoObrigatorio("Digite o nome do professor");
        String cpf = entrada.textoObrigatorio("Digite o CPF do professor");
        String email = entrada.texto("Digite o e-mail do professor (opcional)");
        int siape = entrada.inteiroPositivo("Qual será o SIAPE?");

        if (buscarProfessor(siape) != null) {
            System.out.println("Já existe um professor com esse SIAPE.");
            return;
        }

        String senha = entrada.textoObrigatorio("Qual será a senha?");
        boolean coordenador = entrada.texto("É coordenador? (s/n)").equalsIgnoreCase("s");

        Professor professor = coordenador
                ? new Coordenador(nome, cpf, siape, senha)
                : new Professor(nome, cpf, siape, senha);
        professor.setEmail(email);
        pessoas.add(professor);
        System.out.println(professor.getCargo() + " cadastrado com sucesso!");
    }

    public void adicionarNotas() {
        if (autenticar() == null) {
            return;
        }
        Aluno aluno = pedirAluno();
        if (aluno == null) {
            return;
        }

        int quantidade = entrada.inteiroPositivo("Quantas notas deseja adicionar?");
        for (int i = 1; i <= quantidade; i++) {
            aluno.addNotas(entrada.nota("Digite a nota " + i + ":"));
        }
        System.out.println("Nota(s) adicionada(s)! Média atual: " + formatar(aluno.getMedia()));
    }

    public void listarMembros() {
        System.out.println("Lista de membros:");
        if (pessoas.isEmpty()) {
            System.out.println("Ninguém cadastrado.");
        }
        for (Pessoa p : pessoas) {
            System.out.println("- " + p.getNome());
        }
    }

    public void listarProfessores() {
        System.out.println("Lista de professores:");
        boolean encontrou = false;
        for (Pessoa p : pessoas) {
            if (p instanceof Professor prof) {
                System.out.println(prof.getCargo() + " - Nome: " + prof.getNome() + " | SIAPE: " + prof.getSiape());
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum professor cadastrado.");
        }
    }

    public void localizarAluno() {
        Aluno aluno = pedirAluno();
        if (aluno == null) {
            return;
        }
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("CPF: " + aluno.getCpf());
        System.out.println("E-mail: " + (aluno.getEmail().isEmpty() ? "não informado" : aluno.getEmail()));
        System.out.println("Matrícula: " + aluno.getMatricula());
    }

    public void verificarNotas() {
        Aluno aluno = pedirAluno();
        if (aluno == null) {
            return;
        }
        System.out.println("Aluno: " + aluno.getNome());
        if (aluno.getNotas().isEmpty()) {
            System.out.println("Este aluno ainda não possui notas registradas.");
            return;
        }
        int i = 1;
        for (double nota : aluno.getNotas()) {
            System.out.println("  Nota " + i++ + ": " + nota);
        }
        System.out.println("Média geral: " + formatar(aluno.getMedia()));
    }

    public void listarMediasGerais() {
        Professor professor = autenticar();
        if (professor == null) {
            return;
        }
        if (!professor.podeVerRelatorioGeral()) {
            System.out.println("Apenas coordenadores podem ver o relatório geral.");
            return;
        }

        System.out.println("Médias gerais dos alunos:");
        boolean encontrou = false;
        for (Pessoa p : pessoas) {
            if (p instanceof Aluno a) {
                String media = a.getNotas().isEmpty() ? "sem notas" : formatar(a.getMedia());
                System.out.println("- " + a.getNome() + " (matr. " + a.getMatricula() + ") | Média: " + media);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum aluno cadastrado.");
        }
    }

    private Professor autenticar() {
        int siape = entrada.inteiroPositivo("SIAPE:");
        String senha = entrada.texto("Senha:");
        Professor professor = buscarProfessor(siape);
        if (professor == null || !professor.login(siape, senha)) {
            System.out.println("SIAPE ou senha inválidos.");
            return null;
        }
        return professor;
    }

    private Aluno pedirAluno() {
        Aluno aluno = buscarAluno(entrada.inteiroPositivo("Digite a matrícula do aluno"));
        if (aluno == null) {
            System.out.println("Aluno não encontrado.");
        }
        return aluno;
    }

    private Aluno buscarAluno(int matricula) {
        for (Pessoa p : pessoas) {
            if (p instanceof Aluno a && a.getMatricula() == matricula) {
                return a;
            }
        }
        return null;
    }

    private Professor buscarProfessor(int siape) {
        for (Pessoa p : pessoas) {
            if (p instanceof Professor prof && prof.getSiape() == siape) {
                return prof;
            }
        }
        return null;
    }

    private String formatar(double valor) {
        return String.format("%.2f", valor);
    }
}
