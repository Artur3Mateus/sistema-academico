# Sistema Acadêmico

Projeto inicial que fiz utilizando meus conhecimentos em Java: um sistema de terminal para cadastrar alunos, professores e coordenadores e acompanhar notas.

## Funcionalidades

- Cadastro de alunos, professores e coordenadores
- Lançamento de notas (de 0 a 10), com login de professor ou coordenador
- Consulta de aluno, notas e média
- Relatório geral de médias, restrito a coordenadores

## Conceitos aplicados

| Conceito | Onde |
|---|---|
| Classe abstrata | `Pessoa` |
| Herança | `Aluno`, `Professor`, `Coordenador` |
| Interfaces | `Avaliavel`, `Autenticavel` |
| Polimorfismo | `getCargo()` e `podeVerRelatorioGeral()` |
| Sobrecarga | `addNotas` |
| Encapsulamento | atributos privados e lista de notas somente leitura |

## Como rodar

Requer Java 17 ou mais novo. Na pasta do projeto:

```bash
javac -encoding UTF-8 -d out src/sistemaacademico/*.java
java -cp out sistemaacademico.Main
```

## Exemplo de uso

1. Opção `2`: cadastre um coordenador e guarde o SIAPE e a senha.
2. Opção `1`: cadastre um aluno.
3. Opção `3`: faça login e lance as notas (`7.5` ou `7,5`).
4. Opção `8`: veja o relatório geral.

## Limitações

- Os dados ficam só na memória e se perdem ao fechar o programa.
- As senhas não são criptografadas e aparecem na tela ao digitar. Não use senhas reais.
- O cadastro é livre e o CPF não é validado. Não use dados reais.

## Próximos passos

- Salvar os dados em arquivo ou banco de dados
- Adicionar testes automatizados
