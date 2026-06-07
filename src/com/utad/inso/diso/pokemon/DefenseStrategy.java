package com.utad.inso.diso.pokemon;

public class DefenseStrategy implements IAStrategy {
	public boolean decidir(Inicial jugador) {
		int numero = (int) (Math.random() * 10);			// Entre 0 y 9
		if (numero >= 5) {
			return false;				// Si retorna false, es que va a atacar
		} else {
			return true;				// Si retorna true, es que va a usar su movimiento de estado
		}
	}
	
	public String toString() {
		return "defensa";
	}
}
