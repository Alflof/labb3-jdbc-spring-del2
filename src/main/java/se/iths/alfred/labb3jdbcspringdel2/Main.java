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

    //spring kommer att injecta en instans av userRepository
    private final PersonRepository personRepository;

    //spring anropar denna konstruktor själv
    public Main(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        runMenu();
    }

    private void runMenu() {
        IO.println("Hej!");
        while (true) {
            String choice =
                    IO.readln("\nMeny:\n"
                            + "1. Lägg till person\n"
                            + "2. Visa alla sparade personer\n"
                            + "3. Sök person\n"
                            + "4. Radera person\n"
                            + "5. Lägg till uppgift\n"
                            + "6. Avsluta\n\n"
                            + "Skriv en siffra och tryck Enter: ");

            switch (choice) {
                case "1" -> {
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
                case "2" -> {
                    IO.println("\n2. Visa alla sparade personer:");
                    List<Person> persons = personRepository.findAll();
                    for (Person person : persons) {
                        IO.println(person);
                    }
                }
                case "3" -> {
                    IO.println("\n3. Sök person");
                    int personId = Integer.parseInt(IO.readln("Ange ID för personen du vill söka efter: "));
                    Optional<Person> foundPerson = personRepository.findById(personId);

                    if (foundPerson.isPresent()) {
                        Person person = foundPerson.get();
                        IO.println(person.toString());
                        if (!person.getTaskList().isEmpty())
                            for (Task task : person.getTaskList()) {
                                IO.println(task);
                            }
                        else {
                            IO.println(person.getFirstName() + " saknar uppgifter.");
                        }
                    } else {
                        IO.println("Ingen person med ID " + personId + " hittades.");
                    }
                }
                case "4" -> {
                    IO.println("\n4. Radera person:");
                    int personId = Integer.parseInt(IO.readln("Ange ID för personen du vill ta bort: "));
                    Optional<Person> foundPerson = personRepository.findById(personId);

                    if (foundPerson.isPresent()) {
                        personRepository.deleteById(personId);
                    } else {
                        IO.println("Ingen person med ID " + personId + " hittades.");
                    }

                }
                case "5" -> {
                    IO.println("\n5. Lägg till uppgift:");
                    int personId = Integer.parseInt(IO.readln(
                            "Ange ID för personen du vill lägga till en uppgift på: "));
                    String taskTitle = IO.readln("Ange uppgiftens titel: ");
                    Optional<Person> foundPerson = personRepository.findById(personId);

                    if (foundPerson.isPresent()) {
                        Person person = foundPerson.get();
                        person.addTask(new Task(taskTitle));
                        personRepository.save(person);
                    } else {
                        IO.println("Ingen person med ID " + personId + " hittades.");
                    }
                }
                case "6" -> {
                    IO.println("\n6. Avsluta. Hejdå!");
                    return;
                }
                default -> IO.println("Ogiltigt val, försök igen.");
            }
        }
    }
}
