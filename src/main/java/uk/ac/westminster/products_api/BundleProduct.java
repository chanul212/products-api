package uk.ac.westminster.products_api;

import java.util.ArrayList;
import java.util.List;

public class BundleProduct extends Product {

    private List<Product> items = new ArrayList<>();

    public BundleProduct() {
    }

    public BundleProduct(Long id, String name, double price, List<Product> items) {
        super(id, name, price);
        this.items = items != null ? new ArrayList<>(items) : new ArrayList<>();
    }

    @Override
    public String getSummary() {
        return "Bundle: " + getName() + " (" + items.size() + " items)";
    }

    public List<Product> getItems() {
        return items;
    }

    public void setItems(List<Product> items) {
        this.items = items != null ? new ArrayList<>(items) : new ArrayList<>();
    }
}
