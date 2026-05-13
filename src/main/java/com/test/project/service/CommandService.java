package com.test.project.service;

import com.test.project.command.abstractsCommand.CommandAbstract;
import com.test.project.command.commandEnum.CommandEnum;
import com.test.project.entity.Cart;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * author: user,
 * date: 12.05.2026
 */

@Service
public class CommandService {
    private final Map<CommandEnum, CommandAbstract> commands;

    public CommandService(List<CommandAbstract> commandsList) {
        this.commands = commandsList
                .stream()
                .collect(Collectors.toMap(
                        CommandAbstract::getCommandEnum,
                        commandAbstract -> commandAbstract
                ));
    }

    public void executeCommand(CommandEnum commandEnum, Cart cart){
        commands.get(commandEnum).execute(cart);
    }
}
