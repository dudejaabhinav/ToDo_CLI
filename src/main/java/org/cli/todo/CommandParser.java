package org.cli.todo;

import java.util.Objects;

import org.cli.todo.command.AddCommand;
import org.cli.todo.command.Command;
import org.cli.todo.Constants;
import org.cli.todo.command.DeleteCommand;
import org.cli.todo.command.HelpCommand;
import org.cli.todo.command.ListCommand;
import org.cli.todo.command.StatusUpdateCommand;
import org.cli.todo.command.UpdateCommand;

import static org.cli.todo.Constants.ADD_COMMAND_NAME;
import static org.cli.todo.Constants.DELETE_COMMAND_NAME;
import static org.cli.todo.Constants.LIST_COMMAND_NAME;
import static org.cli.todo.Constants.STATUS_UPDATE_COMMAND_NAME;
import static org.cli.todo.Constants.UPDATE_COMMAND_NAME;


public class CommandParser {
    public void parse(String [] arguments) {
        Command command = new HelpCommand();
        if(Objects.equals(arguments.length, 0)) {
            command.run(arguments);
            return;
        }
        final String commandName = arguments[0];
        final String [] commandArgs = new String[arguments.length - 1];
        for(int i=1; i<arguments.length; i++){
            commandArgs[i-1] = arguments[i];
        }
        command = getCommand(commandName);
        command.run(commandArgs);
    }

    private Command getCommand(String commandName){
        if(Objects.equals(ADD_COMMAND_NAME, commandName)){
            return new AddCommand();
        }
        else if(Objects.equals(LIST_COMMAND_NAME, commandName)){
            return new ListCommand();
        }
        else if(Objects.equals(UPDATE_COMMAND_NAME, commandName)){
            return new UpdateCommand();
        }
        else if(Objects.equals(DELETE_COMMAND_NAME, commandName)) {
            return new DeleteCommand();
        }
        else if(Objects.equals(STATUS_UPDATE_COMMAND_NAME, commandName)) {
            return new StatusUpdateCommand();
        }
        return new HelpCommand();
    }
}
