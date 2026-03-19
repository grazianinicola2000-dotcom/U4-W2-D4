package org.nicolagraziani;

import com.github.javafaker.Faker;
import org.nicolagraziani.entities.Customer;
import org.nicolagraziani.entities.Order;
import org.nicolagraziani.entities.Product;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) {
        Customer c1 = newCustomer();
        Customer c2 = newCustomer();
        Customer c3 = newCustomer();
        Customer c4 = newCustomer();
        Customer c5 = newCustomer();

        Supplier<ArrayList<Product>> productsConstructor = () -> {
            ArrayList<Product> products = new ArrayList<>();
            Random random = new Random();
            Faker faker = new Faker(Locale.ITALIAN);
            for (int i = 0; i < 20; i++) {
                products.add(new Product(faker.commerce().productName(), "books", Math.round(ThreadLocalRandom.current().nextDouble(80, 120) * 100.0) / 100.0));
                products.add(new Product(faker.commerce().productName(), "baby", Math.round(ThreadLocalRandom.current().nextDouble(80, 120) * 100.0) / 100.0));
                products.add(new Product(faker.commerce().productName(), "boys", Math.round(ThreadLocalRandom.current().nextDouble(80, 120) * 100.0) / 100.0));
            }
            return products;
        };

        Supplier<ArrayList<Order>> orders = () -> {
            ArrayList<Order> orders1 = new ArrayList<>();
            for (int i = 0; i < 100; i++) {
                orders1.add(new Order(newProduct(), c1));
                orders1.add(new Order(newProduct(), c2));
                orders1.add(new Order(newProduct(), c3));
                orders1.add(new Order(newProduct(), c4));
                orders1.add(new Order(newProduct(), c5));
            }
            return orders1;
        };

//        System.out.println(orders.get());

        //EXERCISE 1
//        Map<Customer, List<Order>> ordersByCustomer = orders.get().stream().collect(Collectors.groupingBy(Order::getCustomer));
//        System.out.println("EXERCISE 1");
//        ordersByCustomer.forEach((customer, ordersList) -> {
//            System.out.println("Cliente: " + customer);
//            System.out.println("Ordini:");
//            ordersList.forEach(order -> System.out.println("  - " + order));
//        });

        //EXERCISE 2
//        Map<Customer, Double> totalSpent = orders.get().stream().collect(Collectors.groupingBy(Order::getCustomer, Collectors.summingDouble(Order::calculateTotal)));
//        System.out.println("ESERCIZIO 2");
//        totalSpent.forEach((customer, total) -> {
//            System.out.println("Cliente: " + customer);
//            System.out.println("Spesa totale: " + total);
//
//        });

        //EXERCISE 3
//        List<Product> mostExpensiveProducts = productsConstructor.get().stream().sorted(Comparator.comparing(Product::getPrice).reversed()).limit(10).toList();
//        System.out.println("EXERCISE 3");
//        mostExpensiveProducts.forEach(System.out::println);

        //EXERCISE 4
//        double avaregeOrderPrice = orders.get().stream().collect(Collectors.averagingDouble(Order::calculateTotal));
//        System.out.println("La spesa media degli ordini è di: " + avaregeOrderPrice + "$");

        //EXERCISE 5
        Map<String, Double> totalByCategory = productsConstructor.get().stream().collect(Collectors.groupingBy(Product::getCategory, Collectors.summingDouble(Product::getPrice)));
        System.out.println("EXERCISE 5");
        totalByCategory.forEach((category, total) -> {
            System.out.println("Categoria: " + category);
            System.out.println("Totale: " + total);
        });
    }

    public static ArrayList<Product> newProduct() {
        ArrayList<Product> products = new ArrayList<>();
        Random random = new Random();
        Faker faker = new Faker(Locale.ITALIAN);
        for (int i = 0; i < 2; i++) {
            products.add(new Product(faker.commerce().productName(), faker.commerce().department(), Math.round(ThreadLocalRandom.current().nextDouble(80, 120) * 100.0) / 100.0));
        }
        return products;
    }

    public static Customer newCustomer() {
        Random random = new Random();
        Faker faker = new Faker(Locale.ITALIAN);
        return new Customer(faker.name().firstName(), ThreadLocalRandom.current().nextInt(1, 6));
    }
}
