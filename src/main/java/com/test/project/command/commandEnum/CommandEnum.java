package com.test.project.command.commandEnum;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * author: user,
 * date: 12.05.2026
 */

@Getter
@AllArgsConstructor
public enum CommandEnum {
    ADD_PRODUCT("add product to cart"),
    REMOVE_PRODUCT("remove product from cart"),
    GET_PRODUCT_CART("get all products in cart");

    final String description;
}