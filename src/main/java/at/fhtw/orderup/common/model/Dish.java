package at.fhtw.orderup.common.model;

public class Dish extends MenuItem {
    public Dish(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public Station getStation() {
        return Station.KITCHEN;
    }
}
