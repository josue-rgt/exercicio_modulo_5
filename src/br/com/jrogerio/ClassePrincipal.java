package br.com.jrogerio;

public class ClassePrincipal {
	public static void main (String[] args) {
		int idade = Integer.parseInt(args[0]);
		
		if (idade <= 10) {
			System.out.println("Classificação indicada: Filmes Infantil e Família");
			System.out.println("Zootopia\nO Gigante de Ferro\nLilo & Stitch\nProcurando Nemo");
		} else if (idade <= 14) {
			System.out.println("Classificação indicada: Filmes Pré-adolescentes e Adolescentes");
			System.out.println("Harry Potter e a Pedra Filosofal\nPercy Jackson e o Ladrão de Raios\nJogos Vorazes\nAs Branquelas");
		} else if (idade <= 16) {
			System.out.println("Classificação indicada: Filmes Adolescentes e Jovens Adultos");
			System.out.println("Extraordinário\nMaze Runner: Correr ou Morrer\nHomem-Aranha: De Volta ao Lar\nO Show de Truman");
		} else {
			System.out.println("Classificação indicada: Filmes Adultos");
			System.out.println("John Wick\nClube da Luta\nSeven: Os Sete Crimes Capitais\nInterestelar");
		} 
	}
}
