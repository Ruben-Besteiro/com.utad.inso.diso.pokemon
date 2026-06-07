package com.utad.inso.diso.pokemon;

public class Mewtwo extends IA {
	private IAStrategy ias;
	private boolean estaUsandoMovEstado;
	
	public Mewtwo(IAStrategy ias) {
		super(ias);
		this.ias = ias;
		setVida(106);
		setAtaque(154);
		setDefensa(90);
		setVelocidad(130);
		setEstaUsandoMovEstado(false);
	}
	
	public void atacar() {
		setEstaUsandoMovEstado(false);
		super.atacar();
	}

	@Override
	public void movimientoDeEstado() {
		System.out.println("Mewtwo usó Confusión");
		setEstaUsandoMovEstado(true);
		super.atacar();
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
		return "Mewtwo";
	}
}
