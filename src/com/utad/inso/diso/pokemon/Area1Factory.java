package com.utad.inso.diso.pokemon;

public class Area1Factory implements AbstractFactory {
	public IA create() {
		int numPokemon = (int) (Math.random() * 3);
		int numStrategy = (int) (Math.random() * 2);
		IAStrategy ias;
		if(numStrategy == 0) {
			ias = new AttackStrategy();
		} else {
			ias = new DefenseStrategy();
		}
		
		
		switch (numPokemon) {
			case 0:
				return new Pidgey(ias);
			case 1:
				return new Zubat(ias);
			case 2:
				return new Geodude(ias);
			default:
				return null;
		}
	}
}
