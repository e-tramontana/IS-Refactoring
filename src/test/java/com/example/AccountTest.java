package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AccountTest {
    @Test
    public void primaValoreBase() {
        Account acc = new Account(new AccountType(AccountType.AccountKind.BASE), 1);
        assertEquals(6.25, acc.bankCharge());
    }

    @Test
    public void primaValorePremium() {
        Account acc = new Account(new AccountType(AccountType.AccountKind.PREMIUM), 1);
        assertEquals(14.5, acc.bankCharge());
    }

    @Test
    public void dopoValoreBase() {
        Account acc1 = new Account(new AccountType(AccountType.AccountKind.BASE), 1);
        // Dopo il refactoring, sostituire il nome della nuova classe e confrontare i
        // risultati; i risultati dovrebbero essere gli stessi
        Account acc2 = new Account(new AccountType(AccountType.AccountKind.BASE), 1);
        assertEquals(acc1.bankCharge(), acc2.bankCharge());
    }

    @Test
    public void dopoValorePremium() {
        Account acc1 = new Account(new AccountType(AccountType.AccountKind.PREMIUM), 1);
        // Dopo il refactoring, sostituire il nome della nuova classe e confrontare i
        // risultati; i risultati dovrebbero essere gli stessi
        Account acc2 = new Account(new AccountType(AccountType.AccountKind.PREMIUM), 1);
        assertEquals(acc1.bankCharge(), acc2.bankCharge());
    }
}
