package ecommerce.model;

public class Suplemento extends Produto{
	
	private String sabor;
	
	public Suplemento(int numero, String nome, String marca, String categoria, float preco, int estoque, String sabor) {
		
		super(numero, nome, marca, categoria, preco, estoque);
		this.sabor = sabor;
	}
	
	public String getSabor() {
		return sabor;
	}

	public void setSabor(String sabor) {
		this.sabor = sabor;
	}
	
	public void adicionarSabor (String sabor) {
		this.sabor = sabor;
	}
		
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.println("Sabor: " + this.sabor);
	}
}
