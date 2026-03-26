package com.contactservice;

public class App {

    public static void main(String[] args) {
        ContactService service = new ContactService();

        Contact john = new Contact("1", "John", "Doe", "1234567890", "123 Main St");
        Contact jane = new Contact("2", "Jane", "Smith", "0987654321", "456 Elm St");

        service.addContact(john);
        service.addContact(jane);

        service.updatePhone("1", "1112223333");

        System.out.println("Contact Service demo ran successfully.");
        System.out.println("Updated phone for John: " + john.getPhone());
    }
}
