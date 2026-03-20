package model;

import java.util.ArrayList;
import java.util.List;
import observer.StockObserver;

public class Product {
    private int id;
    private String name;
    private int stock;
    private int threshold = 3;

    private List<StockObserver> observers = new ArrayList<>();

    public Product(int id, String name, int stock) {
        this.id = id;
        this.name = name;
        this.stock = stock;
    }

    public boolean reduceStock(int qty) {
        if (qty > stock) return false;
        stock -= qty;

        if (stock < threshold) notifyObservers();
        return true;
    }

    public void addObserver(StockObserver obs) {
        observers.add(obs);
    }

    private void notifyObservers() {
        for (StockObserver obs : observers) {
            obs.onLowStock(this);
        }
    }

    public String getName() { return name; }
    public int getStock() { return stock; }
}