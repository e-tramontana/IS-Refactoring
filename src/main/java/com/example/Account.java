package com.example;

// Esempio di refactoring Sposta Metodo, prima del refactoring

// La classe Account ha il metodo costoScopertura che dipende
// dal tipo di account e quindi dovrebbe essere spostato in AccountType

public class Account {

    private AccountType tipoAcc;
    private int giorniScoperto;

    public Account(AccountType tipoAcc, int giorniScoperto) {
        this.tipoAcc = tipoAcc;
        this.giorniScoperto = giorniScoperto;
    }

    // metodo da spostare nella classe AccountType
    private double costoScopertura() {
        if (tipoAcc.isPremium()) {
            double result = 10;
            if (giorniScoperto > 7) result += (giorniScoperto - 7) * 0.85;
            return result;
        }
        return giorniScoperto * 1.75;
    }

    public double bankCharge() {
        double result = 4.5;
        if (giorniScoperto > 0) result += costoScopertura();
        return result;
    }
}
