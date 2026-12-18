package com.example.demo;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity //tells JPA that this is a database entity

public class Task {

    @Id
    private String id;
    private String title;
    private boolean done;
	public Task() {}

	public Task(String id, String title, boolean done){
        this.id = id;
        this.title = title;
        this.done = done;
    }
    // Getter
    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isDone() {
        return this.done;
    }
    // Setter
    public void setTitle(String title) {
        this.title = title;
    }
    public void setId(String id) {
        this.id = id;
    }
    public void setDone(boolean done) {
        this.done = done;
    }

    
}
