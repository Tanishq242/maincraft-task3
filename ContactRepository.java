package com.maincrafts.contactmanagement;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    // JpaRepository provides findAll(), save(), deleteById(), etc. automatically
}
