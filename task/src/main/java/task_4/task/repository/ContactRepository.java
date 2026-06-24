package task_4.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import task_4.task.entity.Contact;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

}