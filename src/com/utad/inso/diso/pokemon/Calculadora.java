package com.utad.inso.diso.pokemon;

public class Calculadora {
	private static Calculadora calcu;
	
	// Patrón Singleton
	public static Calculadora getInstance() {
		if (calcu == null) {
			calcu = new Calculadora();
		}
		return calcu;
	}
	
	public int calcularDagno(Pokemon atacante, Pokemon defensor) {			// Aquí se calcula e inflige el daño
		if (atacante.getAtaque() != 0 && defensor.getDefensa() != 0) {
			float dagno = (atacante.getAtaque() / defensor.getDefensa() * 20);
			System.out.println(defensor.toString() +  " ha perdido " + dagno + " de vida");
			defensor.setVida(defensor.getVida() - dagno);
		}
		return 0;
	}
}
