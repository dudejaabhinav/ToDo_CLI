package org.cli.todo;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Constants {

    // Store todo_list.json in user's home directory under .todo-cli folder
    public static final String TODO_FILE_PATH = Paths.get(
        System.getProperty("user.home"),
        ".todo-cli",
        "todo_list.json"
    ).toString();

    // Initialize the directory for storing todo_list.json
    static {
        File directory = new File(Paths.get(System.getProperty("user.home"), ".todo-cli").toString());
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    public static String ADD_COMMAND_NAME = "add";
    public static String UPDATE_COMMAND_NAME = "update";
    public static String LIST_COMMAND_NAME = "list";
    public static String DELETE_COMMAND_NAME = "delete";
    public static String STATUS_UPDATE_COMMAND_NAME = "status-update";
    public static String HELP_COMMAND_NAME = "help";


    public static String TODO_STATUS = "to-do";
    public static String IN_PROGRESS_STATUS = "in-progress";
    public static String DONE_STATUS = "done";

}
