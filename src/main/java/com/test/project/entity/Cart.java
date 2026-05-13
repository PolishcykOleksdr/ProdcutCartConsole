package com.test.project.entity;

import com.test.project.repository.ProductRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * author: user,
 * date: 12.05.2026
 */

@Component
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@RequiredArgsConstructor
@Getter
@ToString
public class Cart {
    private final ProductRepository repository;

    private final List<Product> products = new ArrayList<>();

    public void addProduct(int id){
        products.add(repository.getProductById(id));
    }

    public void removeProduct(int id){
        products.remove(repository.getProductById(id));
    }
}
