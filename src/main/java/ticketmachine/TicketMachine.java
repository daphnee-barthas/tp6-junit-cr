package ticketmachine;

/**
 * Simulation d'un distributeur de tickets.
 * Les montants sont des entiers positifs exprimés en centimes.
 */
public class TicketMachine {

    private final int price;
    private int balance;
    private int total;

    /**
     * @param ticketCost prix du ticket en centimes (strictement positif)
     * @throws IllegalArgumentException si le prix n'est pas strictement positif
     */
    public TicketMachine(int ticketCost) {
        if (ticketCost <= 0) {
            throw new IllegalArgumentException("Le prix du ticket doit être positif : " + ticketCost);
        }
        this.price = ticketCost;
    }

    /** @return le prix du ticket */
    public int getPrice() {
        return price;
    }

    /** @return le montant total collecté (tickets imprimés) */
    public int getTotal() {
        return total;
    }

    /** @return le montant inséré et non consommé */
    public int getBalance() {
        return balance;
    }

    /**
     * @param amount montant inséré en centimes (strictement positif)
     * @throws IllegalArgumentException si le montant n'est pas strictement positif
     */
    public void insertMoney(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Le montant inséré doit être positif : " + amount);
        }
        balance += amount;
    }

    /**
     * Rembourse les fonds non utilisés et remet la balance à zéro.
     * @return le montant remboursé
     */
    public int refund() {
        int refunded = balance;
        balance = 0;
        return refunded;
    }

    /**
     * Imprime un ticket si la balance est suffisante.
     * @return true si le ticket a été imprimé, false sinon
     */
    public boolean printTicket() {
        if (balance < price) {
            return false;
        }
        balance -= price;
        total += price;
        return true;
    }
}
