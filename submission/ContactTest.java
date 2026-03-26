/**
 * Name: Lorenzo Ginyard
 * Course: CS-320-10413-M01 Software Test, Automation
 * Assignment: Module Three Milestone - 3-2 Contact Service
 * Date: March 26, 2026
 *
 * Description:
 * This file implements the JUnit tests for the Contact class in the Contact Service application.
 */

package com.contactservice;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    void testValidContactCreation() {
        Contact contact = new Contact("123", "John", "Doe",
                "1234567890", "123 Main St");

        assertEquals("123", contact.getContactID());
        assertEquals("John", contact.getFirstName());
    }

    @Test
    void testInvalidContactID() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "John", "Doe",
                    "1234567890", "123 Main St");
        });
    }

    @Test
    void testContactIDTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "John", "Doe",
                    "1234567890", "123 Main St");
        });
    }

    @Test
    void testContactIDIsNotUpdatable() {
        boolean hasSetter = Arrays.stream(Contact.class.getMethods())
                .anyMatch(method -> method.getName().equals("setContactID"));

        assertFalse(hasSetter);
    }

    @Test
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "VeryLongNameHere", "Doe",
                    "1234567890", "123 Main St");
        });
    }

    @Test
    void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", null, "Doe",
                    "1234567890", "123 Main St");
        });
    }

    @Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "VeryLongNameHere",
                    "1234567890", "123 Main St");
        });
    }

    @Test
    void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", null,
                    "1234567890", "123 Main St");
        });
    }

    @Test
    void testPhoneNotTenDigits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Doe",
                    "12345", "123 Main St");
        });
    }

    @Test
    void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Doe",
                    null, "123 Main St");
        });
    }

    @Test
    void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Doe",
                    "1234567890",
                    "This address is definitely longer than thirty characters");
        });
    }

    @Test
    void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("123", "John", "Doe",
                    "1234567890", null);
        });
    }
}