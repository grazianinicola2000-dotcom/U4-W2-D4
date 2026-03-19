package org.nicolagraziani.entities;

import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class Product {
    private final long id;
    private String name;
    private String category;
    private double price;

    public Product(String name, String category, double price) {
        this.id = ThreadLocalRandom.current().nextInt(100000, 1000000);
        this.name = name;
        this.category = category;
        this.price = price;
    }
    // METHODS

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id && Double.compare(price, product.price) == 0 && Objects.equals(name, product.name) && Objects.equals(category, product.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, category, price);
    }
}
