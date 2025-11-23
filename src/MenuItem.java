abstract class MenuItem {
    private int itemId;
    private String name;
    private double price;
    private String category;
    private static int itemCounter = 1;

    public MenuItem(String name, double price, String category) {
        this.itemId = itemCounter++;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public int getItemId() {
        return this.itemId;
    }
    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return this.price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public String getCategory() {
        return this.category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public abstract String getDetails();
}