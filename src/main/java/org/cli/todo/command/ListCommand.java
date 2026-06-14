package org.cli.todo.command;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Objects;

import static org.cli.todo.Constants.DONE_STATUS;
import static org.cli.todo.Constants.IN_PROGRESS_STATUS;
import static org.cli.todo.Constants.TODO_FILE_PATH;
import static org.cli.todo.Constants.TODO_STATUS;

public class ListCommand implements Command{
    @Override
    public void run(final String [] commandArgs){
        try {
            if (commandArgs.length > 1) {
                help();
                return;
            }
            File f = new File(TODO_FILE_PATH);
            if (!f.isFile()) {
                System.out.println("No tasks have been added yet. Please add a task first.");
                return;
            }
            if (commandArgs.length == 0) {
                System.out.println("Listing all tasks");
                listTasksWithStatus(f, List.of(TODO_STATUS, IN_PROGRESS_STATUS, DONE_STATUS));
            } else {
                String status = commandArgs[0];
                if (!status.equals("to-do") && !status.equals("in-progress") && !status.equals("done")) {
                    System.out.println("Invalid status. Allowed statuses are: to-do, in-progress, done");
                    return;
                }
                System.out.println("Listing tasks with status: " + status);
                listTasksWithStatus(f, List.of(status));
            }
        }
        catch (Exception e) {
            System.out.println("Exception occurred while listing the tasks. " + e.getMessage());
        }
    }

    @Override
    public void help(){
        System.out.println("list (optional)<status> - List all tasks or tasks with a specific status");
    }

    private void listTasksWithStatus(File f, List<String> statuses) throws IOException {
        String taskList = new String(Files.readAllBytes(f.toPath()));
        JSONObject jsonObject = new JSONObject(taskList);
        JSONArray tasks = jsonObject.optJSONArray("tasks");
        if (Objects.isNull(tasks) || tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        boolean taskFound = false;
        System.out.println("TaskId\tTaskDescription\tStatus");
        System.out.println("-------------------------------------------------");
        for (int i = 0; i < tasks.length(); i++) {
            JSONObject task = tasks.getJSONObject(i);
            String status = task.getString("status");
            if (statuses.contains(status)) {
                taskFound = true;
                System.out.print(task.getLong("id") + "\t");
                System.out.print(task.getString("description") + "\t");
                System.out.println(status);
            }
        }
        if (!taskFound) {
            System.out.println("No tasks found with the specified status.");
        }
    }
}
