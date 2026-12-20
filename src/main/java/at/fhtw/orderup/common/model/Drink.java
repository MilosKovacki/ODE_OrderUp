package at.fhtw.orderup.common.model;

public class Drink extends MenuItem {

    private final boolean alcoholic;

    public Drink(int id, String name, double price, boolean alcoholic) {
        super(id, name, price);
        this.alcoholic = alcoholic;
    }

    public Drink(int id, String name, double price) {
        super(id, name, price);
        this.alcoholic = false;
    }

    public boolean isAlcoholic() {
        return alcoholic;
    }

    @Override
    public Station getStation() {
        return Station.BAR;
    }
}
