package ecommerce.model;

public abstract class Produto {
		private int numero;
		private String nome;
		private String marca;
		private String categoria;
		private float preco;
		private int estoque;
		
		public Produto(int numero, String nome, String marca, String categoria, float preco, int estoque) {
			this.numero = numero;
			this.nome = nome;
			this.marca = marca;
			this.categoria = categoria;
			this.preco = preco;
			this.estoque = estoque;
		}

		public int getNumero() {
			return numero;
		}

		public void setNumero(int numero) {
			this.numero = numero;
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public String getMarca() {
			return marca;
		}

		public void setMarca(String marca) {
			this.marca = marca;
		}

		public String getCategoria() {
			return categoria;
		}

		public void setCategoria(String categoria) {
			this.categoria = categoria;
		}

		public double getPreco() {
			return preco;
		}

		public void setPreco(float preco) {
			this.preco = preco;
		}

		public int getEstoque() {
			return estoque;
		}

		public void setEstoque(int estoque) {
			this.estoque = estoque;
		}
		
		public void adicionarEstoque(int quantidade) {
			this.estoque += quantidade;
		}
		
		public void visualizar() {
			System.out.println("\n\n***********************************************************");
			System.out.println("Informações sobre os Produtos:");
			System.out.println("***********************************************************");
			System.out.println("Numero da Produto: " + this.numero);
			System.out.println("Nome do Produto: " + this.nome);
			System.out.println("Marca do Produto: " + this.marca);
			System.out.println("Categoria do Produto: " + this.categoria);
			System.out.printf("Valor do Produto: R$ %.2f%n", this.preco);
			System.out.printf("Quantidade em Estoque: %d%n", this.estoque);
		}
}
