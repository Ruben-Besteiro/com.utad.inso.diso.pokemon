package com.utad.inso.diso.pokemon;

public class Dragonite extends IA {
	private IAStrategy ias;
	
	public Dragonite(IAStrategy ias) {
		super(ias);
		this.ias = ias;
		setVida(91);
		setAtaque(134);
		setDefensa(100);
		setVelocidad(80);
	}

	public final String toString() {
		return "Dragonite";
	}
}
