package com.utad.dawe.model;

public class JugadorJugger {
	//-------- Atributos de la Clase_------
	private String nombre;
	private int dorsal;
	private int kilosGolpeados=0;//Este atributo son los golpes que ha recibido
	private String tiempoEnCampo="";
	
	//Constructor que contiene nombre y dorsal
	public JugadorJugger(String nombre,int dorsal) {
		this.nombre=nombre;
		this.dorsal=dorsal;
	}

	public int getKilosGolpeados() {
		return kilosGolpeados;
	}

	public void setKilosGolpeados(int kilosGolpeados) {
		this.kilosGolpeados = kilosGolpeados;
	}

	public String getTiempoEnCampo() {
		return tiempoEnCampo;
	}

	public void setTiempoEnCampo(String tiempoEnCampo) {
		this.tiempoEnCampo = tiempoEnCampo;
	}

	@Override
	public String toString() {
		return "JugadorJugger \n"
				+ " [nombre=" + nombre + ",\n dorsal=" + dorsal + ",\n "
				+ "kilosGolpeados=" + kilosGolpeados
				+ ", \ntiempoEnCampo=" + tiempoEnCampo + "]";
	}
	
}
