package com.utad.inso.diso.pokemon;
import java.util.Scanner;

public abstract class Inicial extends Pokemon {
	private Scanner s = new Scanner(System.in);
	private int opcion;
	public Estado e;
	protected IA enemigo;
	private static boolean autoAtaque;
	
	public Inicial() {
		super();
		enemigo = GameController.getInstance().enemigo;
	}
	
	public void turno() {	
		System.out.println("Pulsa 1 para atacar. Pulsa 2 para protegerte");
		opcion = s.nextInt();
		switch(opcion) {
			case 1: atacar();
			break;
			case 2: movimientoDeEstado();
		}
	}
	
	public void atacar() {
		setEstaUsandoProteccion(false);
		if (e == null) {						// Si tenemos un estado alterado, llamamos al método atacar de la variable Estado
			super.atacar();
		} else {
			e.atacar();
		}
		
		if (this instanceof Venusaur) {
			System.out.println("Venusaur usó Hoja Afilada");
		} else if (this instanceof Blastoise) {
			System.out.println("Blastoise usó Surf");
		} else if (this instanceof Charizard) {
			System.out.println("Charizard usó Lanzallamas");
		}
	}
	
	public void movimientoDeEstado() {			// En el caso de los iniciales, su movimiento de estado es Protección
		setEstaUsandoProteccion(true);
	}
	
	
	public boolean getAutoAtaque() {
		return autoAtaque;
	}
	
	public static void setAutoAtaque(boolean siONo) {
		autoAtaque = siONo;
	}
}
