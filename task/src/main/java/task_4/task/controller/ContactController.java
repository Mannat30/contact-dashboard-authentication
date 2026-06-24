package task_4.task.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import task_4.task.entity.Contact;
import task_4.task.repository.ContactRepository;

import java.util.List;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    private ContactRepository repository;

    @GetMapping
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }
}