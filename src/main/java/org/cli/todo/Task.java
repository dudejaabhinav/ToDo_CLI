package org.cli.todo;

public class Task {

    private long id;
    private String description;
    private String status;
    private long createdAt;
    private long updatedAt;

    public Task(long id, String description, String status, long createdAt, long updatedAt){
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Task(String description, String status, long createdAt, long updatedAt){
        this.id = -1;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Task withId(long id){
        return new Task(id, this.description, this.status, this.createdAt, this.updatedAt);
    }

    public Task withDescription(String description){
        return new Task(this.id, description, this.status, this.createdAt, this.updatedAt);
    }

    public Task withStatus(String status){
        return new Task(this.id, this.description, status, this.createdAt, this.updatedAt);
    }

    public Task withCreatedAt(long createdAt){
        return new Task(this.id, this.description, this.status, createdAt, this.updatedAt);
    }

    public Task withUpdatedAt(long updatedAt){
        return new Task(this.id, this.description, this.status, this.createdAt, updatedAt);
    }

    public void setId(long id){
        this.id = id;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public void setCreatedAt(long createdAt){
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(long updatedAt){
        this.updatedAt = updatedAt;
    }

    public long getId(){
        return this.id;
    }

    public String getDescription(){
        return this.description;
    }

    public String getStatus(){
        return this.status;
    }

    public long createdAd(){
        return this.createdAt;
    }

    public long updatedAt(){
        return this.updatedAt;
    }
}
