package se.iths.alfred.labb3jdbcspringdel2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.alfred.labb3jdbcspringdel2.model.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}
