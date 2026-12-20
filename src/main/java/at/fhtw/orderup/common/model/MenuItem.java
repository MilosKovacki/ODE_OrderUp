package at.fhtw.orderup.common.model;

public abstract class MenuItem {

    private final int id;
    private String name;
    private double price;

    private boolean sold_out = false;

    public MenuItem(int id, String name, double price) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Jedes MenuItem braucht einen Namen!");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Der Preis eines MenuItems darf nicht negativ sein!");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract Station getStation();

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Jedes MenuItem braucht einen Namen!");
        }
        this.name = name;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Der Preis eines MenuItems darf nicht negativ sein!");
        }
        this.price = price;
    }

    public boolean isSold_out() {
        return sold_out;
    }

    public void setSold_out(boolean sold_out) {
        this.sold_out = sold_out;
    }

    @Override
    public String toString() {
        return "MenuItem{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", sold_out=" + sold_out +
                '}';
    }
}
