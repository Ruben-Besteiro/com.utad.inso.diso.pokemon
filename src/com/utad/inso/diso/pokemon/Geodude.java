package com.utad.inso.diso.pokemon;

public class Geodude extends IA {
	private IAStrategy ias;
	
	public Geodude(IAStrategy ias) {
		super(ias);
		this.ias = ias;
		setVida(40);
		setAtaque(80);
		setDefensa(100);
		setVelocidad(20);
	}
	
	public final String toString() {
		return "Geodude";
	}
}
