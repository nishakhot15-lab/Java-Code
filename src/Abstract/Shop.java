package Abstract;
abstract class Shop1
{
    abstract void checkStock();
    abstract void processPayment();
    abstract void updateInventory();
    abstract void generateInvoice();
}


public class Shop extends Shop1 {
    double amount = 1000;      // Product amount
    double gst = amount * 0.18; // 18% GST
    double total = amount + gst;

    @Override
    void checkStock() {
        System.out.println("Stock Available: Yes");
    }

    @Override
    void processPayment() {
        System.out.println("Payment of Rs." + total + " Processed Successfully");
    }

    @Override
    void updateInventory() {
        System.out.println("Inventory Updated");
    }

    @Override
    void generateInvoice() {
        System.out.println("\n----- INVOICE -----");
        System.out.println("Product Amount : Rs." + amount);
        System.out.println("GST (18%)      : Rs." + gst);
        System.out.println("Total Amount   : Rs." + total);
    }
    public static void main(String[] args) {

        Shop1 app = new Shop();

        app.checkStock();
        app.processPayment();
        app.updateInventory();
        app.generateInvoice();
    }
}










