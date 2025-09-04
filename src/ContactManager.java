import java.io.*;
import java.util.*;

class Contact implements Serializable {
    String name;
    String phone;
    String email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Phone: " + phone + ", Email: " + email;
    }
}
public class ContactManager {
	private static final String FILE_NAME = "contacts.dat";
    private static List<Contact> contacts = new ArrayList<>();
    
	public static void main(String[] args) {
		loadContacts();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Contact Management System =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addContact(sc);
                case 2 -> viewContacts();
                case 3 -> editContact(sc);
                case 4 -> deleteContact(sc);
                case 5 -> saveContacts();
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }

    private static void addContact(Scanner sc) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        String phone;
        while (true) {
            System.out.print("Enter Phone Number (10 digits): ");
            phone = sc.nextLine();
            if (phone.matches("\\d{10}")) break;
            System.out.println("Invalid phone number! Must be exactly 10 digits.");
        }

        String email;
        while (true) {
            System.out.print("Enter Email (@gmail.com): ");
            email = sc.nextLine();
            if (email.matches("^[A-Za-z0-9._%+-]+@gmail\\.com$")) break;
            System.out.println("Invalid email! Must be in @gmail.com format.");
        }

        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact added successfully!");
    }

    private static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }
        System.out.println("\n--- Contact List ---");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i));
        }
    }

    private static void editContact(Scanner sc) {
        viewContacts();
        if (contacts.isEmpty()) return;

        System.out.print("Enter the contact number to edit: ");
        int index = sc.nextInt() - 1;
        sc.nextLine();

        if (index >= 0 && index < contacts.size()) {
            Contact c = contacts.get(index);

            System.out.print("Enter new name (" + c.name + "): ");
            String name = sc.nextLine();
            if (!name.isEmpty()) c.name = name;

            String phone;
            while (true) {
                System.out.print("Enter new phone (" + c.phone + ") or press Enter to skip: ");
                phone = sc.nextLine();
                if (phone.isEmpty() || phone.matches("\\d{10}")) break;
                System.out.println("Invalid phone number! Must be exactly 10 digits.");
            }
            if (!phone.isEmpty()) c.phone = phone;

            String email;
            while (true) {
                System.out.print("Enter new email (" + c.email + ") or press Enter to skip: ");
                email = sc.nextLine();
                if (email.isEmpty() || email.matches("^[A-Za-z0-9._%+-]+@gmail\\.com$")) break;
                System.out.println("Invalid email! Must be in @gmail.com format.");
            }
            if (!email.isEmpty()) c.email = email;

            System.out.println("Contact updated successfully!");
        } else {
            System.out.println("Invalid contact number!");
        }
    }

    private static void deleteContact(Scanner sc) {
        viewContacts();
        if (contacts.isEmpty()) return;

        System.out.print("Enter the contact number to delete: ");
        int index = sc.nextInt() - 1;
        sc.nextLine();

        if (index >= 0 && index < contacts.size()) {
            contacts.remove(index);
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Invalid contact number!");
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadContacts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            contacts = (List<Contact>) ois.readObject();
        } catch (FileNotFoundException e) {
            // No file found, first time running the program
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading contacts: " + e.getMessage());
        }
    }

    private static void saveContacts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(contacts);
            System.out.println("Contacts saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving contacts: " + e.getMessage());
        }
    }

}



