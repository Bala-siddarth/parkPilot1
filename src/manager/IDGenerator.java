package manager;

public class IDGenerator {

    private static int customerCounter = 1001;
    private static int ticketCounter = 1001;
    private static int paymentCounter = 1001;
    private static int slotCounter = 101;

    public static String generateCustomerId() {
        return "CUS" + customerCounter++;
    }

    public static String generateTicketId() {
        return "TKT" + ticketCounter++;
    }

    public static String generatePaymentId() {
        return "PAY" + paymentCounter++;
    }

    public static String generateSlotId() {
        return "SLOT" + slotCounter++;
    }
}
