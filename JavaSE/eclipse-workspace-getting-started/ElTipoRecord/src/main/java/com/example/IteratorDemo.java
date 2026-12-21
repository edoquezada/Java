package com.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class IteratorDemo {

	public static void main(String[] args) {
		List<String> frutas = new ArrayList<>();
		frutas.add("Manzana");
		frutas.add("Pera");
		frutas.add("Platano");
		frutas.add("Naranja");

		System.out.println("=== 1. Recorrer e imprimir con Iterator ===");
		recorrerEImprimir(frutas);

		System.out.println("\n=== 2. Anadir elementos ===");
		anadirElementos(frutas);

		System.out.println("\n=== 3. Borrar elementos con Iterator ===");
		borrarElementos(frutas);
	}

	// 1) Recorrer e imprimir
	static void recorrerEImprimir(List<String> lista) {
		Iterator<String> it = lista.iterator();
		while (it.hasNext()) {
			String fruta = it.next();
			System.out.println(fruta);
		}
	}

	// 2) Anadir elementos
	static void anadirElementos(List<String> lista) {
		// add al final
		lista.add("Kiwi");
		// add en una posicion concreta
		lista.add(0, "Fresa");

		// add mientras se recorre (solo con ListIterator)
		ListIterator<String> it = lista.listIterator();
		while (it.hasNext()) {
			String fruta = it.next();
			if (fruta.equals("Pera")) {
				it.add("Mango"); // se inserta justo despues de "Pera"
			}
		}

		System.out.println("Lista tras anadir: " + lista);
	}

	// 3) Borrar elementos
	static void borrarElementos(List<String> lista) {
		// Forma segura de borrar mientras se recorre: iterator.remove()
		Iterator<String> it = lista.iterator();
		while (it.hasNext()) {
			String fruta = it.next();
			if (fruta.startsWith("P")) {
				it.remove();
			}
		}
		System.out.println("Lista tras borrar los que empiezan por P: " + lista);

		// Otras formas de borrar
		lista.remove("Kiwi");
		lista.removeIf(fruta -> fruta.length() > 6);
		System.out.println("Lista final: " + lista);
	}
}
