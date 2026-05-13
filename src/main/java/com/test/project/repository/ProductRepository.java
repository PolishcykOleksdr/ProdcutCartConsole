package com.test.project.repository;

import com.test.project.entity.Product;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * author: user,
 * date: 12.05.2026
 */

@Repository
public class ProductRepository {
    private List<Product> products;
    private final File jsonDataFile = new File("data/products.json");
    private int counter = 1;

    private final ObjectMapper mapper = new ObjectMapper();

    public ProductRepository() {
        loadProducts();
    }

    private void loadProducts(){
        products = mapper.readValue(jsonDataFile, new TypeReference<>(){});

        for (Product product : products) {
            product.setId(counter++);
        }
    }

    public Product createProduct(Product product) {
        product.setId(counter++);
        products.add(product);
        return product;
    }

    public List<Product> getAllProducts(){
        return products;
    }

    public void printProducts(){
        products.forEach(System.out::println);
    }

    public Product getProductById(int id){
        return products
                .stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElseThrow(NoSuchElementException::new);
    }

    public Product updateProductName(int id, String name){
        Product newProduct = getProductById(id);
        newProduct.setName(name);
        return newProduct;
    }

    public Product updateProductPrice(int id, double price){
        Product newProduct = getProductById(id);
        newProduct.setPrice(price);
        return newProduct;
    }

    public void deleteProduct(int id){
        products.remove(getProductById(id));
    }
}