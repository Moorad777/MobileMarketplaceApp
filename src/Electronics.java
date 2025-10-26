public class Electronics implements Item {
    private final int id;
    private final String manufacturer;
    private final String model;
    private final double price;

    public Electronics(int id, String manufacturer, String model, double price) {
        this.id = id;
        this.manufacturer = manufacturer;
        this.model = model;
        this.price = price;
    }

    @Override
    public int getID() { return this.id; }

    @Override
    public String getManufacturerName() { return this.manufacturer; }

    @Override
    public double getPrice() { return this.price; }

    public String getModel() { return this.model;}

    @Override
    public String toString() {
        return "Electronics{" +
                "id=" + id +
                ", manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                '}';
    }
}
