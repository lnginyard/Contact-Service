/**
 * Name: Lorenzo Ginyard
 * Course: CS-320-10413-M01 Software Test, Automation
 * Assignment: Module Three Milestone - 3-2 Contact Service
 * Date: March 26, 2026
 *
 * Description:
 * This file implements the JUnit tests for the ContactService class in the 
 * Contact Service application.
 */

package com.contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe",
                "1234567890", "123 Main St");

        service.addContact(contact);
        assertDoesNotThrow(() -> service.addContact(
                new Contact("2", "Jane", "Doe",
                        "0987654321", "456 Elm St")));
    }

    @Test
    void testDuplicateID() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe",
                "1234567890", "123 Main St");

        service.addContact(contact);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact);
        });
    }

    @Test
    void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe",
                "1234567890", "123 Main St");

        service.addContact(contact);
        service.deleteContact("1");

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("1");
        });
    }

    @Test
    void testUpdateContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "John", "Doe",
                "1234567890", "123 Main St");

        service.addContact(contact);

        service.updateFirstName("1", "Jane");
        service.updateLastName("1", "Smith");
        service.updatePhone("1", "1112223333");
        service.updateAddress("1", "789 Oak Ave");

        assertEquals("Jane", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("1112223333", contact.getPhone());
        assertEquals("789 Oak Ave", contact.getAddress());
    }

    @Test
    void testUpdateMissingContactThrows() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("missing", "Jane");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("missing", "Smith");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhone("missing", "1112223333");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateAddress("missing", "789 Oak Ave");
        });
    }
}