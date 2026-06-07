package com.utad.inso.diso.pokemon;
import java.util.Scanner;

public class InicialFactory implements AbstractFactory {
	Scanner s = new Scanner(System.in);
	
	public Inicial create() {
		System.out.println("Elige un inicial");
		System.out.println("1: Venusaur");
		System.out.println("2: Blastoise");
		System.out.println("3: Charizard");
		
		int opcion = s.nextInt();
		switch (opcion) {
			case 1:
				return new Venusaur();
			case 2:
				return new Blastoise();
			case 3:
				return new Charizard();
			default:
				return null;
		}
	}
}