package com.utad.inso.diso.pokemon;

public class EstadoConfundido extends Inicial implements Estado {
	public EstadoConfundido() {
		System.out.println("Has sido confundido");
	}
	
	public void atacar() {							// Hay un 50% de probabilidad de atacarnos a nosotros mismos cuando usamos nuestro ataque normal
		if ((int) (Math.random() * 2) == 0) {
			setAutoAtaque(false);
		} else {
			setAutoAtaque(true);
		}
		super.atacar();
	}

	public void movimientoDeEstado() {				// Pero no cuando usamos nuestro movimiento de estado
		setAutoAtaque(false);
		super.movimientoDeEstado();
	}
}
