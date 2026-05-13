package com.test.project.command.abstractsCommand;


import com.test.project.command.commandEnum.CommandEnum;
import com.test.project.entity.Cart;

import java.util.Scanner;

/**
 * author: user,
 * date: 12.05.2026
 */

public abstract class CommandAbstract {
    protected final Scanner sc = new Scanner(System.in);

    public abstract void execute(Cart cart);
    public abstract CommandEnum getCommandEnum();
}
