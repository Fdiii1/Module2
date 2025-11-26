package Service;

import Model.Contact;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class ContactService {
    private List<Contact> contacts = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    public List<Contact> getContacts() { return contacts; }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("The contact list is empty!");
            return;
        }
        int count = 0;
        for (Contact c : contacts) {
            System.out.println(c);
            count++;
            if (count % 5 == 0) {
                System.out.println("Press Enter to continue...");
                sc.nextLine();
            }
        }
    }

    public void addContact() {
        try {
            System.out.print("Phone number: ");
            String phone = sc.nextLine();
            if (!Pattern.matches("\\d{9,12}", phone)) {
                System.out.println("Invalid phone number!");
                return;
            }

            System.out.print("Group: "); 
            String group = sc.nextLine();

            System.out.print("Full name: "); 
            String name = sc.nextLine();

            System.out.print("Gender: "); 
            String gender = sc.nextLine();

            System.out.print("Address: "); 
            String address = sc.nextLine();

            System.out.print("Birthdate (YYYY-MM-DD): "); 
            String bdStr = sc.nextLine();
            LocalDate birthday = bdStr.isEmpty() ? null : LocalDate.parse(bdStr);

            System.out.print("Email: "); 
            String email = sc.nextLine();
            if (!Pattern.matches("^[\\w-.]+@[\\w-]+\\.[a-zA-Z]{2,}$", email)) {
                System.out.println("Invalid email!");
                return;
            }

            Contact c = new Contact(phone, group, name, gender, address, birthday, email);
            contacts.add(c);
            System.out.println("Contact added successfully!");
        } catch (Exception e) {
            System.out.println("Input error: " + e.getMessage());
        }
    }

    public void updateContact() {
        System.out.print("Enter phone number to update: ");
        String phone = sc.nextLine();
        Contact c = contacts.stream().filter(x -> x.getPhone().equals(phone)).findFirst().orElse(null);
        if (c == null) {
            System.out.println("Contact not found!");
            return;
        }
        try {
            System.out.print("Group (" + c.getGroup() + "): "); 
            String group = sc.nextLine();
            if (!group.isEmpty()) c.setGroup(group);

            System.out.print("Full name (" + c.getName() + "): "); 
            String name = sc.nextLine();
            if (!name.isEmpty()) c.setName(name);

            System.out.print("Gender (" + c.getGender() + "): "); 
            String gender = sc.nextLine();
            if (!gender.isEmpty()) c.setGender(gender);

            System.out.print("Address (" + c.getAddress() + "): "); 
            String address = sc.nextLine();
            if (!address.isEmpty()) c.setAddress(address);

            System.out.print("Birthdate (" + c.getBirthday() + ") (YYYY-MM-DD): "); 
            String bdStr = sc.nextLine();
            if (!bdStr.isEmpty()) c.setBirthday(LocalDate.parse(bdStr));

            System.out.print("Email (" + c.getEmail() + "): "); 
            String email = sc.nextLine();
            if (!email.isEmpty()) c.setEmail(email);

            System.out.println("Update successful!");
        } catch (Exception e) {
            System.out.println("Input error: " + e.getMessage());
        }
    }

    public void deleteContact() {
        System.out.print("Enter phone number to delete: ");
        String phone = sc.nextLine();
        Contact c = contacts.stream().filter(x -> x.getPhone().equals(phone)).findFirst().orElse(null);
        if (c == null) {
            System.out.println("Contact not found!");
            return;
        }
        System.out.print("Are you sure you want to delete it (Y/N)? ");
        String confirm = sc.nextLine();
        if (confirm.equalsIgnoreCase("Y")) {
            contacts.remove(c);
            System.out.println("Deleted successfully!");
        } else {
            System.out.println("Delete operation canceled.");
        }
    }

    public void searchContacts() {
        System.out.print("Enter keyword to search (Name/Phone): ");
        String keyword = sc.nextLine().toLowerCase();
        contacts.stream()
                .filter(c -> c.getName().toLowerCase().contains(keyword) || c.getPhone().contains(keyword))
                .forEach(System.out::println);
    }

    public void readFromFile(String path) {
        System.out.print("Clear current contacts and read from file? (Y/N): ");
        String confirm = sc.nextLine();
        if (!confirm.equalsIgnoreCase("Y")) return;

        try {
            // Tạo thư mục cha nếu chưa tồn tại
            File file = new File(path);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                contacts.clear();
                String line;
                while ((line = br.readLine()) != null) {
                    contacts.add(Contact.fromCSV(line));
                }
            }
            System.out.println("File read successfully!");
        } catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        }
    }

    public void saveToFile(String path) {
        System.out.print("Save current contacts to file? (Y/N): ");
        String confirm = sc.nextLine();
        if (!confirm.equalsIgnoreCase("Y")) return;

        try {
            // Tạo thư mục cha nếu chưa tồn tại
            File file = new File(path);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
                for (Contact c : contacts) {
                    bw.write(c.toCSV());
                    bw.newLine();
                }
            }
            System.out.println("File saved successfully!");
        } catch (IOException e) {
            System.out.println("File save error: " + e.getMessage());
        }
    }
}
