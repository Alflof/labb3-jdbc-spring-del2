package se.iths.alfred.labb3jdbcspringdel2.model;

import jakarta.persistence.*;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer taskId;
    @Column(nullable = false, length = 50)
    private String title;
    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;

    public Task() {
    }

    public Task(String title) {
        this.title = title;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public Integer getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public Person getPerson() {
        return person;
    }

    @Override
    public String toString() {
        return "Task{" +
                "taskId=" + taskId +
                ", title='" + title + '\'' +
                '}';
    }
}
