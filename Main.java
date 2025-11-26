import Service.ContactService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactService service = new ContactService();
        Scanner sc = new Scanner(System.in);

        String filePath = "data/contacts.csv";

        while (true) {
            System.out.println("\n=== CONTACT MANAGEMENT ===");
            System.out.println("1. View contacts");
            System.out.println("2. Add new contact");
            System.out.println("3. Update contact");
            System.out.println("4. Delete contact");
            System.out.println("5. Search contacts");
            System.out.println("6. Read from file");
            System.out.println("7. Save to file");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1": service.displayContacts(); break;
                case "2": service.addContact(); break;
                case "3": service.updateContact(); break;
                case "4": service.deleteContact(); break;
                case "5": service.searchContacts(); break;
                case "6": service.readFromFile(filePath); break;
                case "7": service.saveToFile(filePath); break;
                case "0": 
                    System.out.println("Exiting program."); 
                    return;
                default: 
                    System.out.println("Invalid choice!");
            }
        }
    }
}
