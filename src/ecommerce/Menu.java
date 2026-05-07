package ecommerce;

import java.util.Scanner;

import ecommerce.controller.ProdutoController;
import ecommerce.model.Suplemento;

public class Menu {

    private static final Scanner leia = new Scanner(System.in);

    public static void main(String[] args) {

        ProdutoController produtos = new ProdutoController();

        int opcao;

        while (true) {

            System.out.println("*****************************************************");
            System.out.println("                                                     ");
            System.out.println("                VITA LIFE SUPLEMENTOS                ");
            System.out.println("                                                     ");
            System.out.println("*****************************************************");
            System.out.println("                                                     ");
            System.out.println("            1 - Cadastrar Produtos                   ");
            System.out.println("            2 - Listar Produtos                      ");
            System.out.println("            3 - Consultar Produto por número         ");
            System.out.println("            4 - Atualizar Produtos                   ");
            System.out.println("            5 - Excluir Produto                      ");
            System.out.println("            0 - Sair                                 ");
            System.out.println("                                                     ");
            System.out.println("Digite a opção desejada:                             ");

            opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao) {

                case 1:

                    System.out.println("\nCadastrar Produto\n");

                    System.out.println("Número do Produto: ");
                    int numero = leia.nextInt();
                    leia.nextLine();

                    System.out.println("Nome do Produto: ");
                    String nome = leia.nextLine();

                    System.out.println("Marca do Produto: ");
                    String marca = leia.nextLine();

                    System.out.println("Categoria do Produto: ");
                    String categoria = leia.nextLine();

                    System.out.println("Preço do Produto: ");
                    float preco = leia.nextFloat();

                    System.out.println("Quantidade em Estoque: ");
                    int estoque = leia.nextInt();
                    leia.nextLine();

                    System.out.println("Sabor do Produto: ");
                    String sabor = leia.nextLine();

                    Suplemento novoProduto = new Suplemento(
                            numero,
                            nome,
                            marca,
                            categoria,
                            preco,
                            estoque,
                            sabor
                    );

                    produtos.cadastrarProduto(novoProduto);

                    break;

                case 2:

                    System.out.println("\nLista de Produtos\n");

                    produtos.listarProduto();

                    break;

                case 3:

                    System.out.println("\nConsultar Produto\n");

                    System.out.println("Digite o número do produto: ");
                    numero = leia.nextInt();

                    produtos.consultarProduto(numero);

                    break;

                case 4:

                    System.out.println("\nAtualizar Produto\n");

                    System.out.println("Digite o número do produto: ");
                    numero = leia.nextInt();
                    leia.nextLine();

                    System.out.println("Novo nome do Produto: ");
                    nome = leia.nextLine();

                    System.out.println("Nova marca do Produto: ");
                    marca = leia.nextLine();

                    System.out.println("Nova categoria do Produto: ");
                    categoria = leia.nextLine();

                    System.out.println("Novo preço do Produto: ");
                    preco = leia.nextFloat();

                    System.out.println("Novo estoque do Produto: ");
                    estoque = leia.nextInt();
                    leia.nextLine();

                    System.out.println("Novo sabor do Produto: ");
                    sabor = leia.nextLine();

                    Suplemento produtoAtualizado = new Suplemento(
                            numero,
                            nome,
                            marca,
                            categoria,
                            preco,
                            estoque,
                            sabor
                    );

                    produtos.atualizarProduto(produtoAtualizado);

                    break;

                case 5:

                    System.out.println("\nExcluir Produto\n");

                    System.out.println("Digite o número do produto: ");
                    numero = leia.nextInt();
                    leia.nextLine();

            
                    Suplemento produtoExcluir = new Suplemento(
                            numero,
                            "",
                            "",
                            "",
                            0,
                            0,
                            ""
                    );

                    produtos.excluirProduto(produtoExcluir);

                    break;

                case 0:

                    System.out.println("\nVITA LIFE SUPLEMENTOS - A sua saúde começa aqui!");

                    sobre();

                    leia.close();

                    System.exit(0);

                    break;

                default:

                    System.out.println("\nOpção inválida!\n");

                    break;
            }
        }
    }

    public static void sobre() {

        System.out.println("\n*********************************************************");
        System.out.println("Projeto Desenvolvido por:");
        System.out.println("Danielle Caricati");
        System.out.println("github.com/daniellecaricati");
        System.out.println("*********************************************************");
    }
}