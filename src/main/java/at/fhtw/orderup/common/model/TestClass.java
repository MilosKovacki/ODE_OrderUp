package at.fhtw.orderup.common.model;

public class TestClass {
    public static void main(String[] args) {
        MenuItem schnitzel = new Dish(1, "Wiener Schnitzel", 16.90);
        MenuItem bier = new Drink(2, "Bier 0,5 l", 4.80, true);
        MenuItem cola = new Drink(3, "Cola 0,33 l", 4.80, true);

        System.out.println(schnitzel);
        System.out.println(bier);
        System.out.println(cola);

        cola.setSold_out(true);

        System.out.println(cola);
        schnitzel.getStation();
        bier.getStation();
        cola.getStation();
    }
}
