package sistemaacademico;

import java.util.Scanner;

/** Leitura do teclado com validação, usando um único Scanner. */
public class Entrada {
    private final Scanner sc = new Scanner(System.in);

    public String texto(String pergunta) {
        System.out.println(pergunta);
        if (!sc.hasNextLine()) {
            System.out.println("Entrada encerrada.");
            System.exit(0);
        }
        return sc.nextLine().trim();
    }

    public String textoObrigatorio(String pergunta) {
        while (true) {
            String valor = texto(pergunta);
            if (!valor.isEmpty()) {
                return valor;
            }
            System.out.println("Este campo não pode ficar vazio.");
        }
    }

    public int inteiroPositivo(String pergunta) {
        while (true) {
            try {
                int valor = Integer.parseInt(texto(pergunta));
                if (valor > 0) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            System.out.println("Digite um número inteiro maior que zero.");
        }
    }

    /** Aceita tanto 7.5 quanto 7,5. */
    public double nota(String pergunta) {
        while (true) {
            try {
                double valor = Double.parseDouble(texto(pergunta).replace(',', '.'));
                if (valor >= 0 && valor <= 10) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            System.out.println("Digite uma nota entre 0 e 10.");
        }
    }
}
