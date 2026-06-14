package org.cli.todo.command;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Objects;

import static org.cli.todo.Constants.TODO_FILE_PATH;

public class DeleteCommand implements Command{
    @Override
    public void run(final String [] commandArgs){
        try{
            if(!Objects.equals(commandArgs.length, 1)){
                help();
                return;
            }
            File f = new File(TODO_FILE_PATH);
            if(!f.isFile()){
               System.out.println("No tasks have been added yet. Please add a task first.");
               return;
            }
            final long taskId = Long.parseLong(commandArgs[0]);
            deleteTask(f, taskId);
        }
        catch(Exception e){
            System.out.println("Exception occured while deleting the task. "+ e.getMessage());
        }
    }

    @Override
    public void help(){
        System.out.println("delete <taskId> - Delete a task");
    }


    private void deleteTask(File f, long taskId) throws IOException {
        String taskList = new String(Files.readAllBytes(f.toPath()));
        JSONObject jsonObject = new JSONObject(taskList);
        JSONArray tasks = jsonObject.optJSONArray("tasks");
        boolean taskRemoved = false;
        if (Objects.nonNull(tasks)) {
            for(int i = 0; i<tasks.length(); i++){
                JSONObject task = tasks.getJSONObject(i);
                if(task.getLong("id") == taskId){
                    tasks.remove(i);
                    taskRemoved = true;
                    break;
                }
            }
        }
        if(!taskRemoved){
            System.out.println("No task found with id: " + taskId);
            return;
        }
        jsonObject.put("tasks", tasks);
        Files.write(f.toPath(), jsonObject.toString().getBytes());
        System.out.println("Task deleted successfully with id: " + taskId);
    }
}
