package com.example.balleta.Lab_7;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Service
@AllArgsConstructor
public class ProductService {

    private static final List<Product> productList = new ArrayList<>();
    private static long productCount = 0;

    static {
        Product product1 = new Product(++productCount, "NinjaH2r", 2000000.00);
        Product product2 = new Product(++productCount, "Kawasaki", 240000.00);
        Product product3 = new Product(++productCount, "harley", 3000000.99);

        productList.add(product1);
        productList.add(product2);
        productList.add(product3);
    }

    public List<Product> getProducts() { return productList; }

    public Product getProductById(long id) {
        Predicate<? super Product> predicate = product -> product.getId() == id;
        return productList.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Product not found"));
    }

    public Product addProduct(String name, double price){
        return addProduct(++productCount, name, price);
    }

    public Product addProduct(long id, String name, double price) {
        Product product = new Product(id, name, price);
        productList.add(product);
        return product;
    }

    public void deleteProductById(long id) {
        Predicate<? super Product> predicate = product -> product.getId() == id;
        productList.remove(productList.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Product not found")));
    }

    public void updateProductById(long id, String name, double price) {
        Predicate<? super Product> predicate = product -> product.getId() == id;
        Product product = productList.stream()
                .filter(predicate).
                findFirst()
                .map(product1 -> {
                    product1.setName(name.isEmpty()? product1.getName() : name);
                    product1.setPrice(price);
                    return product1;
                })
                .orElseThrow(() -> new NullPointerException("Product not found"));
        deleteProductById(id);
        addProduct(product.getId(), product.getName(), product.getPrice());
    }
}
