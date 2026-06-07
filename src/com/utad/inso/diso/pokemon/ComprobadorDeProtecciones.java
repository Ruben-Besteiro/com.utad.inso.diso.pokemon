package com.utad.inso.diso.pokemon;

public class ComprobadorDeProtecciones {
	boolean alguienUsoProteccion;
	
	// Si alguno de los 2 Pokémons usa Protección, y el otro decide atacar, dicho ataque no cuenta y se avanza al siguiente turno
	// Si ambos deciden protegerse, simplemente no pasa nada
	public boolean comprobarProtecciones(Inicial inicial, IA enemigo) {		
		alguienUsoProteccion = false;
		
		if (inicial.getEstaUsandoProteccion()) {
			System.out.println(inicial.toString() + " usó Protección");
			if (!enemigo.getEstaUsandoProteccion() && !enemigo.getEstaUsandoMovEstado()) {
				System.out.println("El ataque de " + enemigo.toString() + " ha sido en vano");
			}
			alguienUsoProteccion = true;
		}
		if (enemigo.getEstaUsandoProteccion()) {
			System.out.println(enemigo.toString() + " usó Protección");
			if (!inicial.getEstaUsandoProteccion()) {
				System.out.println("El ataque de " + inicial.toString() + " ha sido en vano");
			}
			alguienUsoProteccion = true;
		}
	return alguienUsoProteccion;
	}
}