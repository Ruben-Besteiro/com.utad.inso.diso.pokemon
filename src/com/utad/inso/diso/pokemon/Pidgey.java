package com.utad.inso.diso.pokemon;

public class Pidgey extends IA {
	private IAStrategy ias;
	
	public Pidgey(IAStrategy ias) {
		super(ias);
		this.ias = ias;
		setVida(40);
		setAtaque(45);
		setDefensa(40);
		setVelocidad(56);
	}

	public final String toString() {
		return "Pidgey";
	}
}
