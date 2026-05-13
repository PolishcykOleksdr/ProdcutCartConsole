package com.test.project.command.commnds;

import com.test.project.command.abstractsCommand.RepositoryCallCommand;
import com.test.project.command.commandEnum.CommandEnum;
import com.test.project.entity.Cart;
import com.test.project.repository.ProductRepository;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

/**
 * author: user,
 * date: 12.05.2026
 */

@Component
public class AddProductCommand extends RepositoryCallCommand {

    public AddProductCommand(ProductRepository repository) {
        super(repository);
    }

    @Override
    public void execute(Cart cart) {
        int id = getProductId();

        try{
            cart.addProduct(id);
            System.out.println("Successfully added product with id - " + id);
        }
        catch (NoSuchElementException e){
            System.out.printf("Cannot find a product with id %d, - %s%n",id,e.getMessage());
        }
    }

    @Override
    public CommandEnum getCommandEnum() {
        return CommandEnum.ADD_PRODUCT;
    }
}
