package org.example.servlets;

public class Watch extends Entity {
    private String brand;
    private String type;
    private double price;
    private int quantity;
    private Manufacturer manufacturer;

    public Watch() {}

    public Watch(int id, String brand, String type, double price, int quantity, Manufacturer manufacturer) {
        super(id);
        this.brand = brand;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.manufacturer = manufacturer;
    }


    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Manufacturer getManufacturer() { return manufacturer; }
    public void setManufacturer(Manufacturer manufacturer) { this.manufacturer = manufacturer; }

    @Override
    public String toString() {
        return "Watch{" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", type='" + type + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", manufacturer=" + (manufacturer != null ? manufacturer.getName() : "null") +
                '}';
    }
}
