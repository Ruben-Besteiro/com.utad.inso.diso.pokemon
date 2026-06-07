package com.utad.inso.diso.pokemon;

public class ComprobadorDeDagno {
	private static Calculadora calcu = Calculadora.getInstance();
	
	public void comprobarDagno(Inicial inicial, IA enemigo) {
		if (inicial.getVelocidad() >= enemigo.getVelocidad()) {			// Vemos quién es más rápido para ver quién calcula el daño primero
			calcularAtaqueJugador(inicial, enemigo);
			calcularAtaqueEnemigo(inicial, enemigo);
		} else {
			calcularAtaqueEnemigo(inicial, enemigo);
			calcularAtaqueJugador(inicial, enemigo);
		}
	}

	private void calcularAtaqueEnemigo(Inicial inicial, IA enemigo) {
		if (!enemigo.getEstaUsandoMovEstado() || enemigo instanceof Mewtwo) {	// Si el enemigo es Zubat o Moltres y no está usando su mov. de estado hace un ataque normal
			calcu.calcularDagno(enemigo, inicial);								// Pero si es Mewtwo hace daño normal siempre
		}
	}

	private void calcularAtaqueJugador(Inicial inicial, IA enemigo) {
		if (!inicial.getAutoAtaque()) {									// Ataque normal del jugador
			calcu.calcularDagno(inicial, enemigo);
		} else {
			if (inicial.e instanceof EstadoConfundido) {				// Si estamos confusos y nos toca la probabilidad, nos atacamos a nosotros mismos
				System.out.println(inicial.toString() + " está tan confuso que se hirió a sí mismo");
				calcu.calcularDagno(inicial, inicial);
			} else if (inicial.e instanceof EstadoQuemado) {			// Si estamos quemados, hacemos un ataque normal (con el ataque reducido) pero perdemos 10 de vida
				calcu.calcularDagno(inicial, enemigo);
				inicial.setVida(inicial.getVida() - 10);
			}
		}
	}
}