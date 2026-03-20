package service;

import model.Product;
import java.util.ArrayList;
import java.util.List;

public class InventoryService {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> getAllProducts() {
        return products;
    }
}