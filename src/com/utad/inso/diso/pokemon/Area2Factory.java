package com.utad.inso.diso.pokemon;

public class Area2Factory implements AbstractFactory {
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
				return new Dragonite(ias);
			case 1:
				return new Moltres(ias);
			case 2:
				return new Mewtwo(ias);
			default:
				return null;
		}
	}
}