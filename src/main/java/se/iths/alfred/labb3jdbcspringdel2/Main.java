package se.iths.alfred.labb3jdbcspringdel2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.alfred.labb3jdbcspringdel2.model.Person;
import se.iths.alfred.labb3jdbcspringdel2.model.Task;
import se.iths.alfred.labb3jdbcspringdel2.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Main implements CommandLineRunner {

    //spring kommer att injecta en instans av personRepository
    private final PersonRepository personRepository;

    //spring anropar denna konstruktor själv
    public Main(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) {
        runMenu();
    }

    private void runMenu() {
        IO.println("Hej!");
        while (true) {
            String choice = IO.readln(getMenuPrompt());
            switch (choice) {
                case "1" -> addPerson();
                case "2" -> printAllPersons();
                case "3" -> findPerson();
                case "4" -> deletePerson();
                case "5" -> addTask();
                case "6" -> {
                    IO.println("\n6. Avsluta. Hejdå!");
                    return;
                }
                default -> IO.println("Ogiltigt val, försök igen.");
            }
        }
    }

    private void addPerson() {
        IO.println("\n1. Lägg till person\n");
        String firstName = IO.readln("Ange förnamn: ");
        String lastName = IO.readln("Ange efternamn: ");
        LocalDate dob = LocalDate.parse(IO.readln(
                "Ange födelsedatum t.ex. 1965-11-22 (åååå-mm-dd): "));
        Double income = Double.valueOf(IO.readln("Ange lön t.ex. 40000: "));
        Person person = new Person(firstName, lastName, dob, income);
        personRepository.save(person);
        IO.println("Sparat ny person: " + person.getFirstName() + " " + person.getLastName());
    }

    private void printAllPersons() {
        IO.println("\n2. Visa alla sparade personer:");
        List<Person> persons = personRepository.findAll();

        if (!persons.isEmpty()) {
            for (Person person : persons) {
                IO.println(person);
            }
        } else {
            IO.println("Det finns inga sparade personer.");
        }
    }

    private void findPerson() {
        IO.println("\n3. Sök person");
        int personId = Integer.parseInt(IO.readln("Ange ID för personen du vill söka efter: "));
        Optional<Person> foundPerson = personRepository.findByIdWithTasks(personId);

        if (foundPerson.isPresent()) {
            Person person = foundPerson.get();
            printPersonWithTasks(person);
        } else {
            IO.println("Ingen person med ID " + personId + " hittades.");
        }
    }

    private void deletePerson() {
        IO.println("\n4. Radera person:");
        int personId = Integer.parseInt(IO.readln("Ange ID för personen du vill ta bort: "));
        Optional<Person> foundPerson = personRepository.findByIdWithTasks(personId);

        if (foundPerson.isPresent()) {
            Person person = foundPerson.get();
            printPersonWithTasks(person);
            String confirmDelete = IO.readln("\nVill du ta bort den här personen ? Skriv Y för att bekräfta: ");

            if (confirmDelete.equalsIgnoreCase("Y")) {
                personRepository.delete(person); //behöver ej deleteById eftersom jag redan har person-objekt
                IO.println(person.getFirstName() + " " + person.getLastName() + " har tagits bort.");
            } else {
                IO.println("Borttagning avbruten. "
                        + person.getFirstName() + " " + person.getLastName() + " har inte tagits bort.");
            }
        } else {
            IO.println("Ingen person med ID " + personId + " hittades.");
        }
    }

    private void addTask() {
        IO.println("\n5. Lägg till uppgift:");
        int personId = Integer.parseInt(IO.readln(
                "Ange ID för personen du vill lägga till en uppgift på: "));
        Optional<Person> foundPerson = personRepository.findByIdWithTasks(personId);

        if (foundPerson.isPresent()) {
            Person person = foundPerson.get();
            IO.println("Person hittad: " + person.toString());
            String taskTitle = IO.readln("Ange uppgiftens titel: ");
            person.addTask(new Task(taskTitle));
            personRepository.save(person);
            IO.println("Uppgiften \"" + taskTitle + "\" har lagts till på "
                    + person.getFirstName() + " " + person.getLastName());
        } else {
            IO.println("Ingen person med ID " + personId + " hittades.");
        }
    }

    private void printPersonWithTasks(Person person) {
        IO.println(person.toString());
        if (!person.getTaskList().isEmpty()) {
            IO.println("Uppgifter:");
            for (Task task : person.getTaskList()) {
                IO.println(task);
            }
        } else {
            IO.println(person.getFirstName() + " saknar uppgifter.");
        }
    }

    private String getMenuPrompt() {
        return """
                
                Meny:
                1. Lägg till person
                2. Visa alla sparade personer
                3. Sök person
                4. Radera person
                5. Lägg till uppgift
                6. Avsluta
                
                Skriv en siffra och tryck Enter:\s""";
    }
}
