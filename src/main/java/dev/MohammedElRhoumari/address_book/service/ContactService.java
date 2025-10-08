package dev.MohammedElRhoumari.address_book.service;

import dev.MohammedElRhoumari.address_book.model.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactService {

    List<Contact> getAllContacts();

    Optional<Contact> getContactById(Long id);

    Contact saveContact(Contact contact);

    void deleteContact(Long id);
}
