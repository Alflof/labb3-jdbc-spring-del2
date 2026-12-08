package se.iths.alfred.labb3jdbcspringdel2.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer personId;
    @Column(nullable = false, length = 50)
    private String firstName;
    @Column(nullable = false, length = 50)
    private String lastName;
    @Column(nullable = false)
    private LocalDate dob;
    @Column(nullable = false)
    private Double income;
    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
    private List<Task> taskList = new ArrayList<>();

    public Person(String firstName, String lastName, LocalDate dob, Double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }

    public Person() {
    }

    public void addTask(Task task) {
        taskList.add(task);
        task.setPerson(this);
    }

    public List<Task> getTaskList() {
        return taskList;
    }

    public Integer getPersonId() {
        return personId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Double getIncome() {
        return income;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + personId +
                ", first_name='" + firstName + '\'' +
                ", last_name='" + lastName + '\'' +
                ", dob=" + dob +
                ", income=" + income +
                '}';
    }
}
