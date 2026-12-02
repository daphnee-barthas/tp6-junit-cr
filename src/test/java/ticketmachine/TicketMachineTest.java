package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketMachineTest {

    private static final int PRICE = 50;
    private TicketMachine machine;

    @BeforeEach
    void setUp() {
        machine = new TicketMachine(PRICE);
    }

    @Test
    void s1_priceMatchesInitialization() {
        assertEquals(PRICE, machine.getPrice());
    }

    @Test
    void s2_balanceChangesWhenMoneyInserted() {
        assertEquals(0, machine.getBalance(), "balance initiale nulle");
        machine.insertMoney(10);
        assertEquals(10, machine.getBalance());
        machine.insertMoney(20);
        assertEquals(30, machine.getBalance(), "les montants s'additionnent");
    }

    @Test
    void s3_noTicketIfInsufficientAmount() {
        machine.insertMoney(PRICE - 1);
        assertFalse(machine.printTicket());
        assertEquals(PRICE - 1, machine.getBalance(), "balance inchangée");
        assertEquals(0, machine.getTotal(), "rien de collecté");
    }

    @Test
    void s3_noTicketIfNothingInserted() {
        assertFalse(machine.printTicket());
    }

    @Test
    void s4_ticketPrintedIfExactAmount() {
        machine.insertMoney(PRICE);
        assertTrue(machine.printTicket());
    }

    @Test
    void s4_ticketPrintedIfAmountGreater() {
        machine.insertMoney(PRICE + 1);
        assertTrue(machine.printTicket());
    }

    @Test
    void s4_ticketPrintedIfSufficientAfterSeveralInsertions() {
        machine.insertMoney(30);
        machine.insertMoney(20);
        assertTrue(machine.printTicket());
    }

    @Test
    void s5_balanceDecrementedByPriceOnPrint() {
        machine.insertMoney(PRICE + 30);
        machine.printTicket();
        assertEquals(30, machine.getBalance());
    }

    @Test
    void s5_severalTicketsInARow() {
        machine.insertMoney(2 * PRICE);
        assertTrue(machine.printTicket());
        assertTrue(machine.printTicket());
        assertFalse(machine.printTicket());
        assertEquals(0, machine.getBalance());
    }

    @Test
    void s6_totalUpdatedOnlyWhenTicketPrinted() {
        machine.insertMoney(PRICE);
        assertEquals(0, machine.getTotal(), "pas avant l'impression");
        machine.printTicket();
        assertEquals(PRICE, machine.getTotal());
    }

    @Test
    void s6_totalAccumulatesAcrossTickets() {
        machine.insertMoney(2 * PRICE);
        machine.printTicket();
        machine.printTicket();
        assertEquals(2 * PRICE, machine.getTotal());
    }

    @Test
    void s7_refundReturnsRemainingMoney() {
        machine.insertMoney(70);
        assertEquals(70, machine.refund());
    }

    @Test
    void s7_refundAfterPrintReturnsChange() {
        machine.insertMoney(PRICE + 15);
        machine.printTicket();
        assertEquals(15, machine.refund());
    }

    @Test
    void s7_refundWithNothingInsertedReturnsZero() {
        assertEquals(0, machine.refund());
    }

    @Test
    void s8_refundResetsBalanceToZero() {
        machine.insertMoney(70);
        machine.refund();
        assertEquals(0, machine.getBalance());
        assertEquals(0, machine.refund(), "second remboursement vide");
    }

    @Test
    void s6_refundDoesNotChangeTotal() {
        machine.insertMoney(PRICE + 10);
        machine.printTicket();
        machine.refund();
        assertEquals(PRICE, machine.getTotal());
    }

    @Test
    void s9_cannotInsertNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-1));
        assertEquals(0, machine.getBalance());
    }

    @Test
    void s9_cannotInsertZero() {
        assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(0));
    }

    @Test
    void s10_cannotCreateMachineWithNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1));
    }

    @Test
    void s10_cannotCreateMachineWithZeroPrice() {
        assertThrows(IllegalArgumentException.class, () -> new TicketMachine(0));
    }
}
