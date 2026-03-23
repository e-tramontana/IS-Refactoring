package com.example;

// Esempio di refactoring Sostituisci Temp con Query, prima del refactoring
// Eliminare la variabile temporanea prezzoBase e sostituirla con una query che calcola il prezzo base
// Eliminare la variabile temporanea sconto e sostituirla con una query che calcola lo sconto

public class Prodotto {
	private double quantita;
	private double prezzo;

	public Prodotto(double quantita, double prezzo) {
		this.quantita = quantita;
		this.prezzo = prezzo;
	}

	public double getPrezzo() {
		double prezzoBase = quantita * prezzo;
		double sconto;
		if (prezzoBase > 1000)
			sconto = 0.95;
		else
			sconto = 0.98;
		return prezzoBase * sconto;
	}
}
