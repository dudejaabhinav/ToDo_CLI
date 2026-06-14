package org.cli.todo;

public class ToDo {
    public static void main (String [] args) {
        CommandParser commandParser = new CommandParser();
        commandParser.parse(args);
    }
}
