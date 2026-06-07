package com.utad.inso.diso.pokemon;

public abstract class IA extends Pokemon {
	private IAStrategy ias;
	protected Inicial jugador;
	private boolean decision;
	
	public IA(IAStrategy ias) {
		this.ias = ias;
		jugador = GameController.getInstance().jugador;
		System.out.println("¡Un " + toString() + " salvaje apareció!");
		System.out.println(toString() + " ha escogido la estrategia de " + ias.toString());
	}
	
	
	// Patrón Template Method
	public void turno() {
		decision = decidir();
		movimiento(decision);
	}
	
	
	private boolean decidir() {				// La estrategia hace override de esto y las probabilidades de escoger una cosa u otra cambian
		return this.ias.decidir(jugador);
	}
	
	private void movimiento(boolean decision) {			// La acción del enemigo es generada al azar según la estrategia
		if (!decision) {
			atacar();
		} else {
			movimientoDeEstado();
		}
	}
	
	public void atacar() {
		super.atacar();
		if (this instanceof Pidgey) {						// Mensajes personalizados para cada Pokémon
			System.out.println("Pidgey usó Tornado");
		} else if (this instanceof Zubat) {
			System.out.println("Zubat usó Chupavidas");
		} else if (this instanceof Geodude) {
			System.out.println("Geodude usó Lanzarrocas");
		} else if (this instanceof Dragonite) {
			System.out.println("Dragonite usó Hiperrayo");
		} else if (this instanceof Moltres) {
			System.out.println("Moltres usó Llamarada");
		} else if (this instanceof Mewtwo && !this.getEstaUsandoMovEstado()) {
			System.out.println("Mewtwo usó Psíquico");
		}
	}
	
	public void movimientoDeEstado() {		// Algunos Pokémons tendrán protección y otros podrán alterar el estado de nuestro inicial
		setEstaUsandoProteccion(true);
	}
	
	public boolean getEstaUsandoMovEstado() {
		return false;
		// No tiene nada - no lo hago abstracto para que su redefinición no sea obligatoria
	}
}
