package com.example;

// Esempio di refactoring Sposta Metodo, prima del refactoring

public class AccountType {

    enum AccountKind {
        BASE,
        PREMIUM,
    }

    private AccountKind kind;

    public AccountType(AccountKind kind) {
        this.kind = kind;
    }

    public boolean isPremium() {
        return this.kind == AccountKind.PREMIUM;
    }
}
