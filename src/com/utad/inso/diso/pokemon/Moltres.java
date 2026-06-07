package com.utad.inso.diso.pokemon;

public class Moltres extends IA {
	private IAStrategy ias;
	private boolean estaUsandoMovEstado;
	
	public Moltres(IAStrategy ias) {
		super(ias);
		this.ias = ias;
		setVida(90);
		setAtaque(125);
		setDefensa(90);
		setVelocidad(90);
		setEstaUsandoMovEstado(false);
	}
	
	public void atacar() {
		setEstaUsandoMovEstado(false);
		super.atacar();
	}
	
	@Override
	public void movimientoDeEstado() {
		setEstaUsandoMovEstado(true);
		System.out.println("Moltres usó Fuego Fatuo");
		if (jugador.e == null) {
			jugador.e = new EstadoQuemado();
			
			float ataqueJugador = jugador.getAtaque();
			jugador.setAtaque(ataqueJugador /= 2);
		}
	}

	public boolean getEstaUsandoMovEstado() {
		return estaUsandoMovEstado;
	}
	
	public void setEstaUsandoMovEstado(boolean estaUsandoMovEstado) {
		this.estaUsandoMovEstado = estaUsandoMovEstado;
	}

	public final String toString() {
		return "Moltres";
	}
}
