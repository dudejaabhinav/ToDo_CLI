package org.cli.todo.command;

public class HelpCommand implements Command{
    @Override
    public void run(final String [] commandArgs){
        help();
    }

    @Override
    public void help(){
        System.out.println("Available commands:");
        System.out.println("add <task description> - Add a new task");
        System.out.println("list (optional)<status> - List all tasks or tasks with a specific status");
        System.out.println("update <taskId> <newTaskDescription> - Update an existing task");
        System.out.println("delete <taskId> - Delete a task");
        System.out.println("status-update <taskId> <status> - Update the status of a task");
        System.out.println("help - Show this help message");
    }
}
