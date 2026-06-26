package Enitities;

public class ProdutosImportados extends Produtos {
	private Double Taxa;

	public ProdutosImportados(String nome, Double preco,Double taxa) {
		super(nome, preco);
		Taxa = taxa;
	}

	public Double getTaxa() {
		return Taxa;
	}

	public void setTaxa(Double taxa) {
		Taxa = taxa;
	}
	public Double valorFinal() {
		return preco + Taxa;
	}
	
	@Override
	public String toString() {
		return " Nome Produto: "+nome+"\n"+" Preço: "+valorFinal();
	}
	
	
	

}
