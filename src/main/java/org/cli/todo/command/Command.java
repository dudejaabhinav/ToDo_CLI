package org.cli.todo.command;

public interface Command {
    void run(String [] commandArgs);
    void help();
}
