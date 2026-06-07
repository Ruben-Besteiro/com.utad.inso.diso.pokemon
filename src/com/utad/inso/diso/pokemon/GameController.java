package com.utad.inso.diso.pokemon;

public class GameController {
	private static GameController gc;
	public Inicial jugador;
	public IA enemigo;
	public int combateActual;
	
	// Patrón Abstract Factory
	private InicialFactory inf = new InicialFactory();
	private Area1Factory a1f = new Area1Factory();
	private Area2Factory a2f = new Area2Factory();
	
	// Patrón Facade
	private ComprobadorDeVelocidades cdve = new ComprobadorDeVelocidades();
	private ComprobadorDeProtecciones cdp = new ComprobadorDeProtecciones();
	private ComprobadorDeDagno cdd = new ComprobadorDeDagno();
	private ComprobadorDeVidas cdvi = new ComprobadorDeVidas();
	
	// Patrón Singleton
	public static GameController getInstance() {
		if (gc == null) {
			gc = new GameController();
		}
		return gc;
	}
	
	public static void main(String[] args) {			// El main no hace nada
		GameController.getInstance().juego();
	}
	
	public void juego() {
		jugador = inf.create();							// Lo primero que se hace es crear nuestro inicial
		System.out.println("¡Has escogido a " + jugador.toString() + '!');
		
		
		// Este bucle es donde se desarrolla el juego
		for (combateActual = 0; combateActual < 6; combateActual++) {		// Hay hasta 6 combates
			if (combateActual == 0) {
				System.out.println("Área 1");
			} else if (combateActual == 3) {
				System.out.println("Área 2");
			}
			
			System.out.println("Combate " + (combateActual+1));
			
			if (combateActual < 3) {			// Según por qué combate vayamos los posibles enemigos son diferentes
				enemigo = a1f.create();
			} else {
				enemigo = a2f.create();
			}
			
			while (jugador.getVida() > 0 && enemigo.getVida() > 0) {
				System.out.println("\nJugador: " + jugador.getVida() + "HP. Enemigo: " + enemigo.getVida() + "HP");

				// COMPROBADOR DE VELOCIDADES
				cdve.comprobarVelocidades(jugador, enemigo);

				// COMPROBADOR DE PROTECCIONES
				if (cdp.comprobarProtecciones(jugador, enemigo)) {
					continue;
				}
				
				// COMPROBADOR DE DAÑO
				cdd.comprobarDagno(jugador, enemigo);			// Aquí se llama a la calculadora
			}
			
			// COMPROBADOR DE VIDAS
			cdvi.comprobarVidas(jugador, enemigo);
		}
	}
}