package ecommerce;

import java.util.Scanner;
import ecommerce.model.Produto;
import ecommerce.model.Suplemento;

public class Menu {
	private static final Scanner leia = new Scanner(System.in);
	public static void main(String[] args) {
	
		Suplemento s1 = new Suplemento(2,"Whey Protein", "NaturalLife", "Proteína", 100, 7 ,"Morango");
		s1.visualizar();
		s1.adicionarSabor("Morango");
		s1.visualizar();
	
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
			System.out.println("            5 - Excluir Produto"                      );
			System.out.println("                                                     ");
			System.out.println("Digite a opção desejada:                             ");
			System.out.println("                                                     ");

			opcao = leia.nextInt();

			if (opcao == 0) {
				System.out.println("\nVITA LIFE SUPLEMENTOS - A sua saúde começa aqui!");
				sobre();
                 leia.close();
				System.exit(0);
			}

			switch (opcao) {
				case 1:
					System.out.println("Cadastrar Produtos \n\n");

					break;
				case 2:
					System.out.println("Listar Produtos\n\n");

					break;
				case 3:
					System.out.println("Consultar produtos por número\n\n");

					break;
				case 4:
					System.out.println("Atualizar produtos\n\n");

					break;
				case 5:
					System.out.println("Excluir produtos\n\n");

				default:
					System.out.println("\nOpção Inválida!\n");
					break;
			}
		}
	}
    
	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: ");
		System.out.println("Danielle Caricati - daniellecaricati1@gmail.com");
		System.out.println("github.com/daniellecaricati");
		System.out.println("************************************************************");

	}

}
