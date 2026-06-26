package Enitities;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ProdutosUsados extends Produtos {
	
	private Date dataFabricacao;
    SimpleDateFormat sdf = new SimpleDateFormat("DD/MM/YYYY");

	
	
	public ProdutosUsados(String nome, Double preco, Date dataFabricacao) {
		super(nome,preco);
		this.dataFabricacao = dataFabricacao;
	}

	public Date getDataFabricacao() {
		return dataFabricacao;
	}

	public void setDataFabricacao(Date dataFabricacao) {
		this.dataFabricacao = dataFabricacao;
	}
	
	@Override
	public String toString() {
		return "Nome Produto: "+nome+"\n"+" Preço: "+preco+" | Data de fabricação: "+sdf.format(dataFabricacao)+".";
	}
	

}
