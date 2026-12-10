package se.iths.alfred.labb3jdbcspringdel2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.iths.alfred.labb3jdbcspringdel2.model.Person;

import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Integer> {

    //Jakarta persistence query language, ej vanlig sql
    @Query("""
            SELECT p FROM Person p
            LEFT JOIN FETCH p.taskList
            WHERE p.personId = :person_id
            """)
    Optional<Person> findByIdWithTasks(@Param("person_id") Integer id);

}
