package com.utad.inso.diso.pokemon;

public class ComprobadorDeVelocidades {
	public void comprobarVelocidades(Inicial jugador, IA enemigo) {
		if (jugador.getVelocidad() >= enemigo.getVelocidad()) {			// Hacemos una comparación de velocidades y a quien gana le llega el turno primero
			jugador.turno();
			enemigo.turno();
		} else {
			enemigo.turno();
			jugador.turno();
		}
	}
}