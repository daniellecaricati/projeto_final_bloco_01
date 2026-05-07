package ecommerce.controller;

import java.util.ArrayList;
import ecommerce.model.Produto;
import ecommerce.repository.EcommerceRepository;

public class ProdutoController implements EcommerceRepository{
	
	private ArrayList<Produto> listaProdutos = new ArrayList<Produto>();
	
	@Override
	public void cadastrarProduto(Produto produto) {
		listaProdutos.add(produto);
		System.out.println("Produto cadastrado com sucesso!");	
	}

	@Override
	public void listarProduto() {
		if (listaProdutos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado.");
			return;
		}
		for (Produto produto : listaProdutos) {
			produto.visualizar();		
		}
		
	}

	@Override
	public void consultarProduto(int numero) {
		for(Produto produto : listaProdutos) {
			if(produto.getNumero() == numero) {
				produto.visualizar();
			}
		}
		System.out.println("Produto não encontrado.");
	}

	@Override
	public void atualizarProduto(Produto produto) {
		for (int i = 0; i < listaProdutos.size(); i++) {
            if (listaProdutos.get(i).getNumero() == produto.getNumero()) {
                listaProdutos.set(i, produto);
                System.out.println("Produto atualizado!");
                return;
            }
		}
		System.out.println("Produto não encontrado para atualizar.");
	}

	@Override
	public void excluirProduto(Produto produto) {
		
		Produto produtoRemover = null;
		
		for(Produto item : listaProdutos) {
			
			if(item.getNumero() == produto.getNumero()) {
				produtoRemover = item;	
			}
		}
		
		if (produtoRemover != null) {
            listaProdutos.remove(produtoRemover);
            System.out.println("Produto removido com sucesso!");
        } else {
            System.out.println("Produto não encontrado para remover.");
        }
	}
}
