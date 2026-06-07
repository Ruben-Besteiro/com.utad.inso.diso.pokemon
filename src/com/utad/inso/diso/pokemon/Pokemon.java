package com.utad.inso.diso.pokemon;

public abstract class Pokemon {
	private float vidaMaxima;
	private float vida;
	private float ataque;
	private float defensa;
	private float velocidad;
	private boolean estaUsandoProteccion;
	
	public Pokemon() {
		estaUsandoProteccion = false;
	}
	
	public void atacar() {
		estaUsandoProteccion = false;
	}
	
	// Getters y setters
	
	public float getVidaMaxima() {
		return vidaMaxima;
	}
	
	public float getVida() {
		return vida;
	}
	
	public float getAtaque() {
		return ataque;
	}
	
	public float getDefensa() {
		return defensa;
	}
	
	public float getVelocidad() {
		return velocidad;
	}
	
	public boolean getEstaUsandoProteccion() {
		return estaUsandoProteccion;
	}
	
	public void setVidaMaxima(float vidaMaxima) {
		this.vidaMaxima = vidaMaxima;
	}
	
	public void setVida(float vida) {
		this.vida = vida;
	}
	
	public void setAtaque(float ataque) {
		this.ataque = ataque;
	}
	
	public void setDefensa(float defensa) {
		this.defensa = defensa;
	}
	
	public void setVelocidad(float velocidad) {
		this.velocidad = velocidad;
	}
	
	public void setEstaUsandoProteccion(boolean estaUsandoProteccion) {
		this.estaUsandoProteccion = estaUsandoProteccion;
	}
}