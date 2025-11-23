class Beverage extends MenuItem {
    private String size;
    private String temperature;
    public Beverage(String name, double price, String size, String temperature) {
        super(name, price, "Beverage");
        this.size = size;
        this.temperature = temperature;
    }
    public String getSize() {
        return this.size;
    }
    public void setSize(String size) {
        this.size = size;
    }
    public String getTemperature() {
        return this.temperature;
    }
    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }
    @Override
    public String getDetails() {
        return "ID: " + getItemId() + ", Name: " + this.getName() + ", Price: " + this.getPrice() + ", Category: " + this.getCategory() + ", Size: " + this.size + ", Temperature: " + this.temperature;
    }
}
