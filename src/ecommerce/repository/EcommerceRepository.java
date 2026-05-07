package ecommerce.repository;

import ecommerce.model.Produto;

public interface EcommerceRepository {
	
	public void cadastrarProduto(Produto produto);
	public void listarProduto();
	public void consultarProduto(int numero);
	public void atualizarProduto(Produto produto);
	public void excluirProduto(Produto produto);
	
}
