package application;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

<<<<<<< Updated upstream:src/application/Program.java
public class Program {
=======
import develop.entidades.Bibliotecario;
import develop.entidades.Estudante;
import develop.entidades.Funcionario;
import develop.entidades.Livro;
import develop.entidades.Material;
import develop.entidades.Professor;
import develop.entidades.Usuario;
import develop.servicos.Acervo;
import develop.servicos.Biblioteca;
import develop.servicos.BuscaMaterialServico;
import develop.servicos.DevolverMaterialServico;
import develop.servicos.EmprestarMaterialServico;

public class Main {
>>>>>>> Stashed changes:src/application/Main.java
    public static void main(String[] args) {
        ArrayList<Material> materiais = new ArrayList<>();
        BuscaMaterialServico buscaServico = new BuscaMaterialServico();
        EmprestarMaterialServico emprestarServico = new EmprestarMaterialServico();
        DevolverMaterialServico devolverServico = new DevolverMaterialServico();

        Acervo acervo = new Acervo(materiais, buscaServico, emprestarServico, devolverServico);

        Biblioteca biblioteca = new Biblioteca();
        int contadorId = 1;
        int opcao;
        Scanner sc = new Scanner(System.in);
        Usuario usuarioLogado = null;
        do {
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Logar");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    int tipoCadastro;
                    System.out.println("1 - Estudante");
                    System.out.println("2 - Funcionario");
                    System.out.println("3 - Professor");
                    System.out.println("4 - Bibliotecario");
                    tipoCadastro = sc.nextInt();
                    sc.nextLine();

                    switch (tipoCadastro) {
                        case 1:
                            System.out.println("Digite o nome:");
                            String nome = sc.nextLine();

                            System.out.println("Digite o email:");
                            String email = sc.nextLine();

                            System.out.println("Digite a instituicao:");
                            String instituicao = sc.nextLine();

                            System.out.println("Digite a data de nascimento (yyyy-MM-dd):");
                            String dataStr = sc.nextLine();
                            LocalDate dataNascimento = LocalDate.parse(dataStr);

                            System.out.println("Digite o cargo:");
                            String cargo = sc.nextLine();

                            // usa o contador para gerar o ID automaticamente
                            Integer id = contadorId++;

                            Estudante estudante = new Estudante(nome, dataNascimento, id, cargo, email, instituicao);
                            biblioteca.adicionarUsuario(estudante);
                            usuarioLogado = estudante;
                            break;

                        case 2:
                            System.out.println("Digite o nome:");
                            String nome1 = sc.nextLine();

                            System.out.println("Digite o email:");
                            String email1 = sc.nextLine();

                            System.out.println("Digite o departamento:");
                            String departamento = sc.nextLine();

                            System.out.println("Digite a data de nascimento (yyyy-MM-dd):");
                            String dataStr1 = sc.nextLine();
                            LocalDate dataNascimento1 = LocalDate.parse(dataStr1);

                            System.out.println("Digite o cargo:");
                            String cargo1 = sc.nextLine();

                            // usa o contador para gerar o ID automaticamente
                            Integer id1 = contadorId++;
                            Funcionario funcionario = new Funcionario(nome1, dataNascimento1, id1, cargo1, email1,
                                    departamento);
                            biblioteca.adicionarUsuario(funcionario);
                            usuarioLogado = funcionario;
                            break;
                        case 3:
                            System.out.println("Digite o nome:");
                            String nome2 = sc.nextLine();

                            System.out.println("Digite o email:");
                            String email2 = sc.nextLine();

                            System.out.println("Digite o departamento:");
                            String departamento1 = sc.nextLine();

                            System.out.println("Digite a instituicao:");
                            String instituicao1 = sc.nextLine();

                            System.out.println("Digite a data de nascimento (yyyy-MM-dd):");
                            String dataStr2 = sc.nextLine();
                            LocalDate dataNascimento2 = LocalDate.parse(dataStr2);

                            System.out.println("Digite o cargo:");
                            String cargo2 = sc.nextLine();

                            Integer id2 = contadorId++;

                            Professor professor = new Professor(nome2, dataNascimento2, id2, cargo2, email2,
                                    instituicao1, departamento1);
                            biblioteca.adicionarUsuario(professor);
                            usuarioLogado = professor;
                            break;
                        case 4:
                            System.out.println("Digite o nome:");
                            String nome3 = sc.nextLine();

                            System.out.println("Digite o email:");
                            String email3 = sc.nextLine();

                            System.out.println("Digite a data de nascimento (yyyy-MM-dd):");
                            String dataStr3 = sc.nextLine();
                            LocalDate dataNascimento3 = LocalDate.parse(dataStr3);

                            System.out.println("Digite o cargo:");
                            String cargo3 = sc.nextLine();

                            Integer id3 = contadorId++;
                            Bibliotecario bibliotecario = new Bibliotecario(nome3, dataNascimento3, id3, cargo3,
                                    email3);
                            biblioteca.adicionarUsuario(bibliotecario);
                            usuarioLogado = bibliotecario;
                            break;
                    }
                    break;

                case 2:
                    System.out.println("Digite seu email:");
                    String emailLogin = sc.nextLine();
                    usuarioLogado = biblioteca.buscarUsuario(emailLogin);
                    if (usuarioLogado == null) {
                        System.out.println("Usuário não encontrado!");
                    }
                    break;

                case 0:
                    return;

            }
        } while (usuarioLogado == null);

        do {
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Buscar livro");
            System.out.println("3 - Emprestar livro");
            System.out.println("4 - Devolver livro");
            System.out.println("5 - Renovar empréstimo");
            System.out.println("6 - Cadastrar usuário");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    if (usuarioLogado instanceof Bibliotecario) {
                        System.out.println("Adicione o nome do titulo:");
                        String titulo = sc.nextLine();

                        System.out.println("Adicione a data de lançamento:");
                        String data = sc.nextLine();
                        LocalDate ano = LocalDate.parse(data);


                        System.out.println("Digite o tipo (livro/revista/quadrinhos):");
                        String tipo = sc.nextLine();

<<<<<<< Updated upstream:src/application/Program.java

=======
                        System.out.println("Adicione o genero do livro");
                        String genero = sc.nextLine();

                        System.out.println("Adicione uma descrição breve");
                        String descricao = sc.nextLine();

                        System.out.println("Adicione o autor do livro");
                        String autor = sc.nextLine();

                        Livro livro = new Livro(titulo, ano, tipo, genero, descricao, autor);
                        acervo.getMateriais().add(livro);

                    } else {
                        System.out.println("Sem permissão!");
                    }
                    break;

                case 2:

                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

            }
        } while (opcao != 0);
>>>>>>> Stashed changes:src/application/Main.java
        sc.close();

    }
}