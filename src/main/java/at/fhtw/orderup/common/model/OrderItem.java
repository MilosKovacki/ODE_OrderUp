package at.fhtw.orderup.common.model;

import java.time.LocalDateTime;
import java.util.Map;

public class OrderItem {
    int id;
    MenuItem menuItem;
    String note;
    OrderStatus orderStatus;
    Map<OrderStatus, LocalDateTime> timestamps;

    public OrderItem(MenuItem menuItem, String note) {
        if (menuItem == null) {
            throw new IllegalArgumentException("Das MenuItem existiert nicht");
        }
        this.menuItem = menuItem;
        this.note = note;
        this.orderStatus = OrderStatus.NEW;
    }

    public OrderItem(MenuItem menuItem) {
        if (menuItem == null) {
            throw new IllegalArgumentException("Das MenuItem existiert nicht");
        }
        this.menuItem = menuItem;
        this.orderStatus = OrderStatus.NEW;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setMenuItem(MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        if (orderStatus == null) {
            throw new IllegalArgumentException("Status darf nicht null sein");
        }
        this.orderStatus = orderStatus;
        timestamps.put(orderStatus, LocalDateTime.now());
    }

    public int getId() {
        return id;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public String getNote() {
        return note;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public Map<OrderStatus, LocalDateTime> getTimestamps() {
        return timestamps;
    }
}