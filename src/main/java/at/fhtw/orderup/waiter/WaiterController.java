package at.fhtw.orderup.waiter;

import at.fhtw.orderup.common.model.Dish;
import at.fhtw.orderup.common.model.Drink;
import at.fhtw.orderup.common.model.MenuItem;
import at.fhtw.orderup.common.model.OrderItem;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

public class WaiterController {

    @FXML
    private ComboBox<String> tableComboBox;

    @FXML
    private ListView<MenuItem> menuListView;

    @FXML
    private ListView<OrderItem> cartListView;

    @FXML
    private Label totalLabel;

    private final ObservableList<MenuItem> menuItems = FXCollections.observableArrayList();
    private final Map<String, ObservableList<OrderItem>> cartsByTable = new LinkedHashMap<>();

    @FXML
    public void initialize() {
        for (int i = 1; i <= 10; i++) {
            String table = "Tisch " + i;
            tableComboBox.getItems().add(table);
            cartsByTable.put(table, FXCollections.observableArrayList());
        }

        menuListView.setItems(menuItems);
        loadMenuFromResource("/at/fhtw/orderup/waiter/menu.csv");

        tableComboBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                cartListView.setItems(cartsByTable.get(newVal));
                updateTotal();
            }
        });

        tableComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onAddItem() {
        String table = tableComboBox.getValue();
        MenuItem selected = menuListView.getSelectionModel().getSelectedItem();
        if (table == null || selected == null || selected.isSold_out()) {
            return;
        }
        cartsByTable.get(table).add(new OrderItem(selected, ""));
        updateTotal();
    }

    @FXML
    private void onSendOrder() {
        String table = tableComboBox.getValue();
        if (table == null) {
            return;
        }
        ObservableList<OrderItem> items = cartsByTable.get(table);
        if (items.isEmpty()) {
            return;
        }
        showInfo("Bestellung für " + table + " vorgemerkt (" + items.size() + " Positionen).");
    }

    @FXML
    private void onRequestBill() {
        String table = tableComboBox.getValue();
        if (table == null) {
            return;
        }
        double total = calculateTotal(cartsByTable.get(table));
        showInfo(String.format("Rechnung %s: %.2f EUR", table, total));
    }

    private void loadMenuFromResource(String resourcePath) {
        InputStream in = getClass().getResourceAsStream(resourcePath);
        if (in == null) {
            showError("Menüdatei nicht gefunden: " + resourcePath);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank() || line.startsWith("#")) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length < 4) {
                    continue;
                }
                int id = Integer.parseInt(parts[0].trim());
                String type = parts[1].trim().toUpperCase();
                String name = parts[2].trim();
                double price = Double.parseDouble(parts[3].trim());
                boolean soldOut = parts.length > 4 && Boolean.parseBoolean(parts[4].trim());

                MenuItem item = "DRINK".equals(type)
                        ? new Drink(id, name, price)
                        : new Dish(id, name, price);
                item.setSold_out(soldOut);
                menuItems.add(item);
            }
        } catch (IOException | NumberFormatException e) {
            showError("Fehler beim Laden der Speisekarte: " + e.getMessage());
        }
    }

    private void updateTotal() {
        String table = tableComboBox.getValue();
        double total = table == null ? 0.0 : calculateTotal(cartsByTable.get(table));
        totalLabel.setText(String.format("Summe: %.2f EUR", total));
    }

    private double calculateTotal(ObservableList<OrderItem> items) {
        if (items == null) {
            return 0.0;
        }
        double sum = 0.0;
        for (OrderItem entry : items) {
            sum += entry.getMenuItem().getPrice();
        }
        return sum;
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}