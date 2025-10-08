package dev.MohammedElRhoumari.address_book.repository;

import dev.MohammedElRhoumari.address_book.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
}
