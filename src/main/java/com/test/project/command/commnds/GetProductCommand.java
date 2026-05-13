package com.test.project.command.commnds;

import com.test.project.command.abstractsCommand.CommandAbstract;
import com.test.project.command.commandEnum.CommandEnum;
import com.test.project.entity.Cart;
import org.springframework.stereotype.Component;

/**
 * author: user,
 * date: 12.05.2026
 */

@Component
public class GetProductCommand extends CommandAbstract {

    @Override
    public void execute(Cart cart) {
        System.out.println("Cart products: " + cart.getProducts());
    }

    @Override
    public CommandEnum getCommandEnum() {
        return CommandEnum.GET_PRODUCT_CART;
    }
}
