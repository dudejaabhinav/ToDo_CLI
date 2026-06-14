package org.cli.todo.command;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Objects;

import static org.cli.todo.Constants.TODO_FILE_PATH;

public class StatusUpdateCommand implements Command{
    @Override
    public void run(final String [] commandArgs){
        try{
            if(!Objects.equals(commandArgs.length, 2)){
                help();
                return;
            }
            File f = new File(TODO_FILE_PATH);
            if(!f.isFile()){
                System.out.println("No tasks have been added yet. Please add a task first.");
                return;
            }
            final long taskId = Long.parseLong(commandArgs[0]);
            final String status = commandArgs[1];
            if(!status.equals("to-do") && !status.equals("in-progress") && !status.equals("done")){
                System.out.println("Invalid status. Allowed statuses are: to-do, in-progress, done");
                return;
            }
            statusUpdateTask(f, taskId, status);
        }
        catch(NumberFormatException e){
            System.out.println("Please pass a valid task id");
        }
        catch (Exception e){
            System.out.println("Exception occured while updating the status. "+ e.getMessage());
        }
    }

    @Override
    public void help(){
        System.out.println("status-update <taskId> <status> - Update the status of a task");
    }

    private void statusUpdateTask(File f, long taskId, String status) throws IOException {
        String taskList = new String(Files.readAllBytes(f.toPath()));
        JSONObject jsonObject = new JSONObject(taskList);
        JSONArray tasks = jsonObject.optJSONArray("tasks");
        boolean taskUpdated = false;
        if (Objects.nonNull(tasks)) {
            for(int i = 0; i<tasks.length(); i++){
                JSONObject task = tasks.getJSONObject(i);
                if(task.getLong("id") == taskId){
                    task.put("status", status);
                    task.put("updatedAt", System.currentTimeMillis());
                    taskUpdated = true;
                    break;
                }
            }
        }
        if(!taskUpdated){
            System.out.println("No task found with id: " + taskId);
            return;
        }
        jsonObject.put("tasks", tasks);
        Files.write(f.toPath(), jsonObject.toString().getBytes());
        System.out.println("Task status updated successfully");
        System.out.print(taskId + "\t");
        System.out.println(status);
    }
}
