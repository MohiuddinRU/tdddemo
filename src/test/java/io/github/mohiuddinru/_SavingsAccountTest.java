package io.github.mohiuddinru;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class _SavingsAccountTest {

    @Test
    public void shouldStartWithInitialBalance() {
        SavingsAccount account = new SavingsAccount(1000.0);
        assertEquals(1000.0, account.getBalance());
    }

}
