package Aplication;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import Enitities.Produtos;
import Enitities.ProdutosImportados;
import Enitities.ProdutosUsados;


public class Program {

	public static void main(String[] args) throws ParseException {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		List<Produtos> prod = new ArrayList<>();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.print("Quantos produtos deseja cadastrar: ");
		Integer N_produtos = sc.nextInt();
		
		for (int i = 0; i < N_produtos; i++) {
			sc.nextLine();
			System.out.println("Para produtos usados digite U, I para importados e N para Nacionais novos: ");
			String tipoProduto = sc.nextLine();
			System.out.print("Digite o nome do produto: ");
			String nome = sc.nextLine();
			System.out.print("Digite o preço do item ");
			Double preco = sc.nextDouble();
			if(tipoProduto.charAt(0)=='N') {
				Produtos pN = new Produtos(nome,preco);
				prod.add(pN);
			}
			
			if(tipoProduto.charAt(0) == 'U' ) {
				System.out.print("digite a data de fabricação: ");
				String data = (sc.next());
				Produtos pu = new ProdutosUsados(nome,preco,sdf.parse(data));
				prod.add(pu);
				
			}
			if(tipoProduto.charAt(0) == 'I') {
				System.out.print("Digite a taxa alfandegaria: ");
				Double taxa = sc.nextDouble();
				Produtos pi = new ProdutosImportados(nome,preco,taxa);
				prod.add(pi);
				
			}
			
		}
		
		for(Produtos x : prod) {
			System.out.println("");
			System.out.println(x);
			System.out.println("_________________________________________________");
			
		}
		
		
		

		
	}

}
