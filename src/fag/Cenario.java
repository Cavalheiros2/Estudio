package fag;

import fag.Objetos.Filme;
import java.util.Scanner;

public class Cenario {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Filme filmeum=new Filme();
		Filme filmedois=new Filme();
		
		System.out.println("Digite o titulo do filme");
		filmeum.setTitulo(ler.nextLine());
		System.out.println("Qual avaiacao voce da a esse filme");
		filmeum.setAvaliacao(ler.nextDouble());
		ler.nextLine();
		
		System.out.println("Digite o titulo do filme");
		filmedois.setTitulo(ler.nextLine());
		System.out.println("Qual avaiacao voce da a esse filme");
		filmedois.setAvaliacao(ler.nextDouble());
		ler.nextLine();

		System.out.println(filmeum.exibir());
		System.out.println(filmedois.exibir());

	}

}
