package com.test.project.entity;

import lombok.*;

/**
 * author: user,
 * date: 12.05.2026
 */

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Product {
    private int id;
    private String name;
    private double price;
}