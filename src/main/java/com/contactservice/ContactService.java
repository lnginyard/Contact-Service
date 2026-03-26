/**
 * Name: Lorenzo Ginyard
 * Course: CS-320-10413-M01 Software Test, Automation
 * Assignment: Module Three Milestone - 3-2 Contact Service
 * Date: March 26, 2026
 *
 * Description:
 * This file implements the ContactService class for the Contact Service application.
 */

package com.contactservice;

import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private Map<String, Contact> contacts = new HashMap<>();

    // Add contact (must have unique ID)
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }

        if (contacts.containsKey(contact.getContactID())) {
            throw new IllegalArgumentException("Duplicate contact ID");
        }

        contacts.put(contact.getContactID(), contact);
    }

    // Delete contact by ID
    public void deleteContact(String contactID) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact does not exist");
        }

        contacts.remove(contactID);
    }

    // Update methods
    public void updateFirstName(String contactID, String firstName) {
        getContact(contactID).setFirstName(firstName);
    }

    public void updateLastName(String contactID, String lastName) {
        getContact(contactID).setLastName(lastName);
    }

    public void updatePhone(String contactID, String phone) {
        getContact(contactID).setPhone(phone);
    }

    public void updateAddress(String contactID, String address) {
        getContact(contactID).setAddress(address);
    }

    // Helper method
    private Contact getContact(String contactID) {
        if (!contacts.containsKey(contactID)) {
            throw new IllegalArgumentException("Contact does not exist");
        }
        return contacts.get(contactID);
    }
}