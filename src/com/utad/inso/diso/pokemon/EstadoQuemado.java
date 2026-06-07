package com.utad.inso.diso.pokemon;

public class EstadoQuemado extends Inicial implements Estado {
	public EstadoQuemado() {							// Cuando nos quemamos, nuestro ataque se reduce a la mitad, igual que en el juego
		if (this.e == null) {
			System.out.println("Has sido quemado");
			setAtaque(getAtaque() / 2);
		}
	}
	
	public void atacar() {								// Cuando atacamos con el estado quemado notificamos al usuario y la deducción de 10 HP se hace en el ComprobadorDeDagno
		setAutoAtaque(true);
		super.atacar();
		System.out.println("Has recibido 10 de dagno por atacar estando quemado");
	}

	public void movimientoDeEstado() {					// Cuando usamos el movimiento de estado no recibimos daño
		setAutoAtaque(false);
		super.movimientoDeEstado();
	}
}
