class Food extends MenuItem {
    private String spiceLevel;
    private int preparationTime;

    public Food(String name, double price, String spiceLevel, int preparationTime) {
        super(name, price, "food");
        this.spiceLevel = spiceLevel;
        this.preparationTime = preparationTime;
    }

    public String getSpiceLevel() {
        return this.spiceLevel;
    }
    public void setSpiceLevel(String spiceLevel) {
        this.spiceLevel = spiceLevel;
    }
    public int getPreparationTime() {
        return this.preparationTime;
    }
    public void setPreparationTime(int preparationTime) {
        this.preparationTime = preparationTime;
    }
    @Override
    public String getDetails() {
        return "ID: " + getItemId() + ", Name: " + this.getName() + ", Price: " + this.getPrice() + ", Category: " + this.getCategory() + ", Spice: " + this.spiceLevel + ", Preparation Time: " + this.preparationTime + "min";
    }
}
