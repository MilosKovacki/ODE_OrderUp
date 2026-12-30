package at.fhtw.orderup.kitchen;

import at.fhtw.orderup.common.model.Dish;
import at.fhtw.orderup.common.model.OrderItem;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;

public class KitchenController {

    @FXML
    private ListView<OrderItem> newListView;

    @FXML
    private ListView<OrderItem> inProgressListView;

    @FXML
    private ListView<OrderItem> readyListView;

    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        newListView.setCellFactory(list -> createCell());
        inProgressListView.setCellFactory(list -> createCell());
        readyListView.setCellFactory(list -> createCell());
        addTestItems();
        statusLabel.setText("Keine Verbindung, nur Testdaten");
    }

    public void shutdown() {
        System.out.println("Küche geschlossen");
    }

    @FXML
    private void startItem() {
        moveItem(newListView, inProgressListView);
    }

    @FXML
    private void finishItem() {
        moveItem(inProgressListView, readyListView);
    }

    private void moveItem(ListView<OrderItem> from, ListView<OrderItem> to) {
        OrderItem item = from.getSelectionModel().getSelectedItem();
        if (item == null) {
            statusLabel.setText("Bitte zuerst ein Gericht auswählen");
            return;
        }
        from.getItems().remove(item);
        to.getItems().add(item);
        statusLabel.setText(item.getMenuItem().getName() + " verschoben");
    }

    private void addTestItems() {
        newListView.getItems().add(new OrderItem(new Dish(1, "Wiener Schnitzel", 16.90)));
        newListView.getItems().add(new OrderItem(new Dish(4, "Gulasch", 13.50), "extra scharf"));
        newListView.getItems().add(new OrderItem(new Dish(5, "Käsespätzle", 12.90), "ohne Zwiebel"));
    }

    private ListCell<OrderItem> createCell() {
        return new ListCell<>() {
            @Override
            protected void updateItem(OrderItem item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else if (item.getNote() == null || item.getNote().isBlank()) {
                    setText(item.getMenuItem().getName());
                } else {
                    setText(item.getMenuItem().getName() + " (" + item.getNote() + ")");
                }
            }
        };
    }
}
