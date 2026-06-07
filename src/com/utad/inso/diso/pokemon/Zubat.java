package com.utad.inso.diso.pokemon;

public class Zubat extends IA {
	private IAStrategy ias;
	private boolean estaUsandoMovEstado;
	
	public Zubat(IAStrategy ias) {
		super(ias);
		this.ias = ias;
		setVida(40);
		setAtaque(45);
		setDefensa(40);
		setVelocidad(55);
		setEstaUsandoMovEstado(false);
	}
	
	public void atacar() {
		setEstaUsandoMovEstado(false);
		super.atacar();
	}

	@Override
	public void movimientoDeEstado() {			// Supersónico confunde al jugador si su estado alterado es nulo
		setEstaUsandoMovEstado(true);
		System.out.println("Zubat usó Supersónico");
		if (jugador.e == null) {
			jugador.e = new EstadoConfundido();
		}
	}
	
	public boolean getEstaUsandoMovEstado() {
		return estaUsandoMovEstado;
	}
	
	public void setEstaUsandoMovEstado(boolean estaUsandoMovEstado) {
		this.estaUsandoMovEstado = estaUsandoMovEstado;
	}

	public final String toString() {
		return "Zubat";
	}
}
