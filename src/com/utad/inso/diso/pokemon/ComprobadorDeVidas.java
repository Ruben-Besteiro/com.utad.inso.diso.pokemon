package com.utad.inso.diso.pokemon;

public class ComprobadorDeVidas {
	public void comprobarVidas(Inicial inicial, IA enemigo) {
		if (inicial.getVida() <= 0) {										// Si el jugador muere, el juego termina
			System.out.println("Has muerto");
			System.exit(0);
		}
		
		if (enemigo.getVida() <= 0) {										// Si el enemigo muere, le damos feedback al jugador y en el GameController el contador de combates aumenta
			System.out.println(enemigo.toString() + " ha muerto");
		}
	
		if (GameController.getInstance().combateActual == 2) {				// Cuando pasamos el área 1 se cura al jugador
			System.out.println("Has superado el área 1");
			System.out.println("Has sido curado\n");
			inicial.setVida(inicial.getVidaMaxima());
			inicial.e = null;
		} else if (GameController.getInstance().combateActual == 5) {		// Y cuando pasamos el área 2 el juego termina
			System.out.println("GG");
		}
	
	}
}
