package com.utad.dawe.app;

import java.util.Random;

import com.utad.dawe.model.JugadorJugger;

public class principal {
	//Tiempo hace referencia a minutos
	static int []tiempo= new int[10];
	static Random random = new Random();
	static int registroJ1[]= new int[10];
	static int registroJ2[]= new int[10];

	public static void main(String[] args) {
		JugadorJugger j1 = new JugadorJugger("Gabriel", 12);
		JugadorJugger j2 = new JugadorJugger("Andres", 10);
		estadisticas(j1, j2);

		System.out.println("kilos de golpes en la ronda 5\n" + "J1: " + registroJ1[4] + "\nJ2 :" + registroJ2[4]
				+ "Tiempo de los dos jugadores en la ronda 5: " + tiempo[4]);
		System.out.println("kilos de golpes en la ronda 10\n" + "J1: " + registroJ1[9] + "\nJ2 :" + registroJ2[9]
				+ "Tiempo de los dos jugadores en la ronda 10: " + tiempo[9]);
	}
	public static void estadisticas (JugadorJugger j1, JugadorJugger j2) {
		for(int i=0;i<tiempo.length;i++) {
			tiempo[i]=+tiempo[0]+3;
			System.out.println("Jornada:"+(i+1));
			j1.setKilosGolpeados(random.nextInt(100));
				registroJ1[i]= j1.getKilosGolpeados();
			j2.setKilosGolpeados(random.nextInt(100));
			registroJ2[i]= j2.getKilosGolpeados();
			
			}
	}

}
