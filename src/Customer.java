class Customer extends Person {
    private String customerId;
    private int loyaltyPoints;
    private static int customerCounter = 1;

    public Customer(String name, String phoneNumber) {
        super(name, phoneNumber);
        this.customerId = "C" + String.format("%03d", customerCounter++);
        this.loyaltyPoints = 0;
    }

    public void addLoyaltyPoints(double totalAmount) {
        if (totalAmount > (double)1000000.0F) {
            this.loyaltyPoints += 2;
        } else if (totalAmount > (double)500000.0F) {
            ++this.loyaltyPoints;
        }

    }

    public double getDiscount() {
        if (this.loyaltyPoints > 5) {
            return 0.1;
        } else {
            return this.loyaltyPoints > 3 ? 0.05 : (double)0.0F;
        }
    }

    public String getCustomerId() {
        return this.customerId;
    }

    public int getLoyaltyPoints() {
        return this.loyaltyPoints;
    }
    @Override
    public String getInfo() {
        return "ID: " + customerId + ", Name: " + this.getName() + ", Phone: " + this.getPhoneNumber() + ", Loyalty Points: " + this.loyaltyPoints;
    }
}