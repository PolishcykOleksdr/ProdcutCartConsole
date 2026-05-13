package com.test.project.command.abstractsCommand;

import com.test.project.repository.ProductRepository;

/**
 * author: user,
 * date: 12.05.2026
 */

public abstract class RepositoryCallCommand extends CommandAbstract {
    protected final ProductRepository repository;

    public RepositoryCallCommand(ProductRepository repository) {
        this.repository = repository;
    }

    public int getProductId(){
        System.out.println("Write an id of the product: ");
        System.out.println("Available products: ");
        repository.printProducts();

        return sc.nextInt();
    }
}
