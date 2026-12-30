package sistemaacademico;

public class Main {
    public static void main(String[] args) {
        Entrada entrada = new Entrada();
        Secretaria secretaria = new Secretaria(entrada);
        String opcao = "";

        while (!opcao.equals("9")) {
            System.out.println("\nBem-vindo ao sistema acadêmico, o que deseja?");
            System.out.println("*-----------------------------------------------------*");
            System.out.println("1. Cadastrar novo aluno");
            System.out.println("2. Cadastrar novo professor/coordenador");
            System.out.println("3. Adicionar notas a um aluno (requer login)");
            System.out.println("4. Listar comunidade acadêmica");
            System.out.println("5. Listar professores");
            System.out.println("6. Localizar aluno");
            System.out.println("7. Verificar notas e média de um aluno");
            System.out.println("8. Relatório geral de médias (coordenador)");
            System.out.println("9. Sair");
            opcao = entrada.texto("Escolha uma opção:");

            switch (opcao) {
                case "1" -> secretaria.cadastrarAluno();
                case "2" -> secretaria.cadastrarProfessor();
                case "3" -> secretaria.adicionarNotas();
                case "4" -> secretaria.listarMembros();
                case "5" -> secretaria.listarProfessores();
                case "6" -> secretaria.localizarAluno();
                case "7" -> secretaria.verificarNotas();
                case "8" -> secretaria.listarMediasGerais();
                case "9" -> System.out.println("Encerrando o sistema. Até logo!");
                default -> System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }
}
