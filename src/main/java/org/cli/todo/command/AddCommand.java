package org.cli.todo.command;

import org.cli.todo.Task;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Objects;

import static org.cli.todo.Constants.TODO_FILE_PATH;
import static org.cli.todo.Constants.TODO_STATUS;

public class AddCommand implements Command{
    @Override
    public void run(final String [] commandArgs) {
        try{
            if(commandArgs.length < 1){
                help();
                return;
            }
            File f = new File(TODO_FILE_PATH);
            if(!f.isFile()){
                f.createNewFile();
                System.out.println("File created successfully at " + f.getAbsolutePath());
            }
            final String taskDescription = mapToTaskDescription(commandArgs);
            addTask(f, taskDescription);
        }
        catch(Exception e){
            System.out.println("Exception occured while adding the new item. "+ e.getMessage());
        }
    }

    @Override
    public void help() {
        System.out.println("add <task description> - Add a new task");
    }

    private void addTask(File f, String taskDescription) throws Exception {
        JSONObject task = createTask(taskDescription);
        String taskList = new String(Files.readAllBytes(f.toPath())).trim();
        if(taskList.isEmpty()){
            taskList = "{\"tasks\": []}";
        }
        JSONObject jsonObject = new JSONObject(taskList);
        JSONArray tasks = jsonObject.optJSONArray("tasks");
        if(Objects.isNull(tasks) || tasks.isEmpty()){
            task.put("id", 1);
            jsonObject.put("tasks", new JSONArray().put(task));
        }
        else{
            long id = tasks.getJSONObject(tasks.length() - 1).getLong("id") + 1;
            task.put("id", id);
            tasks.put(task);
            jsonObject.put("tasks", tasks);
        }
        Files.write(f.toPath(), jsonObject.toString().getBytes());
        System.out.println("Task added successfully");
        System.out.print(task.getLong("id") + "\t");
        System.out.print(task.getString("description") + "\t");
        System.out.println(TODO_STATUS);
    }

    private JSONObject createTask(String taskDescription){
        JSONObject task = new JSONObject();
        task.put("description", taskDescription);
        task.put("status", TODO_STATUS);
        task.put("createdAt", System.currentTimeMillis());
        task.put("updatedAt", System.currentTimeMillis());
        return task;
    }

    private String mapToTaskDescription(String [] commandArgs){
        StringBuilder taskDescription = new StringBuilder();
        for(int i=0; i<commandArgs.length; i++){
            taskDescription.append(commandArgs[i]);
            taskDescription.append(" ");
        }
        return taskDescription.toString();
    }
}
