import java.util.ArrayList;
import java.util.List;

class Order {
    private int orderId;
    private Customer customer;
    private List<MenuItem> items;
    private double totalAmount;
    private static int orderCounter = 1;

    public Order(Customer customer) {
        this.orderId = orderCounter++;
        this.customer = customer;
        this.items = new ArrayList();
        this.totalAmount = 0.0;
    }

    public void addItem(MenuItem item) {
        this.items.add(item);
    }

    public void calculateTotal() {
        this.totalAmount = 0.0;

        for(MenuItem item : this.items) {
            this.totalAmount += item.getPrice();
        }

        this.customer.addLoyaltyPoints(this.totalAmount);
        double discount = this.customer.getDiscount();
        this.totalAmount *= 1 - discount;
    }

    public String getOrderSummary() {
        StringBuilder itemsList = new StringBuilder();

        for(int i = 0; i < this.items.size(); ++i) {
            itemsList.append(((MenuItem)this.items.get(i)).getName());
            if (i < this.items.size() - 1) {
                itemsList.append(" - ");
            }
        }

        return "Order ID: " + orderId + ", Customer: " + this.customer.getName() + ", Total Amount: " + this.totalAmount + "\nItems: " + itemsList.toString();
    }

    public int getOrderId() {
        return this.orderId;
    }
    public Customer getCustomer() {
        return this.customer;
    }
    public double getTotalAmount() {
        return this.totalAmount;
    }
    public List<MenuItem> getItems() {
        return this.items;
    }
}