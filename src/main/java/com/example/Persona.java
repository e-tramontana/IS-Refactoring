package com.example;
// Esempio di refactoring Estrai Classe, prima del refactoring

// La classe Persona si deve separare dalla classe Telefono, 
// che si occupa di gestire i dati relativi al numero di telefono

public class Persona {
	private String _name;

	// Dati relativi al numero di telefono, che dovrebbero essere in una classe
	// separata
	private String _officeAreaCode;
	private String _officeNumber;

	public String getName() {
		return _name;
	}

	// Metodo che restituisce il numero di telefono, che dovrebbe essere in una
	// classe separata
	public String getTelephoneNumber() {
		return ("(" + _officeAreaCode + ") " + _officeNumber);
	}

	public String getOfficeAreaCode() {
		return _officeAreaCode;
	}

	public void setOfficeAreaCode(String arg) {
		_officeAreaCode = arg;
	}

	public String getOfficeNumber() {
		return _officeNumber;
	}

	public void setOfficeNumber(String arg) {
		_officeNumber = arg;
	}
}