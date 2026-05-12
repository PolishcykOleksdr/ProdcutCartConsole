package com.test.project.command.commnds;

import com.test.project.command.abstractsCommand.CommandAbstract;
import com.test.project.command.commandEnum.CommandEnum;
import com.test.project.entity.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * author: user,
 * date: 12.05.2026
 */

@Component
@RequiredArgsConstructor
public class GetProductCommand extends CommandAbstract {
    private final Cart cart;

    @Override
    public void execute() {
        System.out.println("Cart products: " + cart.getProducts());
    }

    @Override
    public CommandEnum getCommandEnum() {
        return CommandEnum.GET_PRODUCT_CART;
    }
}
