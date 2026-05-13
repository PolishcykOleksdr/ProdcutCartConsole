package com.test.project.service;

import com.test.project.command.commandEnum.CommandEnum;
import com.test.project.entity.Cart;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * author: user,
 * date: 12.05.2026
 */

@Service
public class ApplicationService {
    private final CommandService commandService;
    private final ObjectProvider<Cart> cartProvider;
    private final Scanner sc = new Scanner(System.in);
    private final Map<Integer, String> commandList = new HashMap<>();

    public ApplicationService(CommandService commandService, ObjectProvider<Cart> cartProvider) {
        this.commandService = commandService;
        this.cartProvider = cartProvider;
        initCommands();
    }

    private void initCommands(){
        for (int i = 0; i < CommandEnum.values().length; i++) {
            commandList.put(i + 1, CommandEnum.values()[i].getDescription());
        }
    }

    public void startApplication(){
        Cart cart = cartProvider.getObject();
        System.out.println("Hello user!");
        while (true){
            System.out.println("Please pick one of the commands: ");
            commandList.forEach(
                    (key, value) -> System.out.printf("(%d) %s%n", key, value)
            );

            int commandId = sc.nextInt();

            try{
                CommandEnum commandEnum = Arrays.stream(CommandEnum.values())
                        .filter(
                                c -> Objects.equals(c.getDescription(), commandList.get(commandId))
                        )
                        .findFirst()
                        .orElseThrow();
                commandService.executeCommand(commandEnum, cart);
            }
            catch (NoSuchElementException e){
                System.out.println("Cannot find a command - " + e.getMessage());
            }
        }
    }
}
