package com.maincrafts.contactmanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*") // Allows frontend (HTML) to call this API from any origin
@RequestMapping("/api")
public class ContactController {

    @Autowired
    private ContactRepository repo;

    /**
     * POST /api/contacts
     * Accepts a new contact form submission and saves it to MySQL.
     */
    @PostMapping("/contacts")
    public ResponseEntity<Contact> submitContact(@RequestBody Contact contact) {
        Contact saved = repo.save(contact);
        return ResponseEntity.ok(saved);
    }

    /**
     * GET /api/contacts
     * Returns all contacts from MySQL as a JSON array.
     * This is the new endpoint added in Task 3.
     */
    @GetMapping("/contacts")
    public List<Contact> getAllContacts() {
        return repo.findAll(); // Spring Data JPA automatically queries the DB
    }

    /**
     * DELETE /api/contacts/{id}
     * Deletes a specific contact by ID (bonus admin feature).
     */
    @DeleteMapping("/contacts/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.ok("com.maincrafts.contactmanagement.Contact deleted successfully.");
    }
}
