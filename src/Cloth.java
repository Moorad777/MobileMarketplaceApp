public class Cloth implements Item {

    private final int id;
    private final String manufacturer;
    private final int size;
    private final double price;

    public Cloth(int id, String manufacturer, int size, double price) {
        this.id = id;
        this.manufacturer = manufacturer;
        this.size = size;
        this.price = price;
    }

    @Override
    public int getID() { return this.id; }

    @Override
    public String getManufacturerName() { return this.manufacturer; }

    @Override
    public double getPrice() { return this.price;}

    public int getSize() { return size; }

    @Override
    public String toString() {
        return "Cloth{" +
                "id=" + id +
                ", manufacturer='" + manufacturer + '\'' +
                ", size=" + size +
                ", price=" + price +
                '}';
    }
}
