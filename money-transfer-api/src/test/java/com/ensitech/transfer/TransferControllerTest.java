package com.ensitech.transfer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TransferControllerTest {
    @Test
    void testTransferSuccess() {
        AccountService service = new AccountService();
        boolean result = service.transfer("A1", "A2", 200);
        assertTrue(result);
        assertEquals(800, service.getAccount("A1").getBalance());
        assertEquals(700, service.getAccount("A2").getBalance());
    }

    @Test
    void testTransferFail() {
        AccountService service = new AccountService();
        boolean result = service.transfer("A1", "A2", 2000);
        assertFalse(result);
    }
}
