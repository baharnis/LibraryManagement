import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. Add Magazine");
            System.out.println("3. Add DVD");
            System.out.println("4. List All Materials");
            System.out.println("5. List by Type");
            System.out.println("6. Borrow Material");
            System.out.println("7. Return Material");
            System.out.println("8. Reserve Material");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number!");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("ISBN: "); String id = scanner.nextLine();
                    System.out.print("Title: "); String title = scanner.nextLine();
                    System.out.print("Author: "); String author = scanner.nextLine();
                    System.out.print("Year: "); int year = Integer.parseInt(scanner.nextLine());
                    library.addMaterial(new Book(id, title, author, year));
                }
                case 2 -> {
                    System.out.print("ID: "); String id = scanner.nextLine();
                    System.out.print("Title: "); String title = scanner.nextLine();
                    System.out.print("Year: "); int year = Integer.parseInt(scanner.nextLine());
                    library.addMaterial(new Magazine(id, title, year));
                }
                case 3 -> {
                    System.out.print("ID: "); String id = scanner.nextLine();
                    System.out.print("Title: "); String title = scanner.nextLine();
                    System.out.print("Year: "); int year = Integer.parseInt(scanner.nextLine());
                    library.addMaterial(new DVD(id, title, year));
                }
                case 4 -> library.listAllMaterials();
                case 5 -> {
                    System.out.print("Enter type (Book/Magazine/DVD): ");
                    String type = scanner.nextLine().toLowerCase();
                    switch (type) {
                        case "book" -> library.listByType(Book.class);
                        case "magazine" -> library.listByType(Magazine.class);
                        case "dvd" -> library.listByType(DVD.class);
                        default -> System.out.println("Invalid type.");
                    }
                }
                case 6 -> {
                    System.out.print("Enter ID to borrow: ");
                    String id = scanner.nextLine();
                    library.borrowMaterial(id);
                }
                case 7 -> {
                    System.out.print("Enter ID to return: ");
                    String id = scanner.nextLine();
                    library.returnMaterial(id);
                }
                case 8 -> {
                    System.out.print("Enter ID to reserve: ");
                    String id = scanner.nextLine();
                    System.out.print("Your name: ");
                    String user = scanner.nextLine();
                    library.reserveMaterial(id, user);
                }
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice");
            }
        }

        scanner.close();
    }
}
