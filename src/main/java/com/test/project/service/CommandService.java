package com.test.project.service;

import com.test.project.command.abstractsCommand.CommandAbstract;
import com.test.project.command.commandEnum.CommandEnum;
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

    public void executeCommand(CommandEnum commandEnum){
        commands.get(commandEnum).execute();
    }

    public String getCommandDescriptions(){
        return commands
                .keySet()
                .stream()
                .map(CommandEnum::getDescription)
                .collect(Collectors.joining());
    }
}