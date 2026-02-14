package exercise.MVC;

import exercise.CRUD.Product;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;
import java.util.Scanner;

public class ProductView {

    private Scanner scanner;

    public ProductView() {
        this.scanner = new Scanner(System.in);
    }

    // Display menu
    public void displayMenu() {
        String menu = """
                ╔════════════════════════════════════╗
                ║   PRODUCT MANAGEMENT SYSTEM        ║
                ╠════════════════════════════════════╣
                ║  1. Create Product                 ║
                ║  2. Update Product                 ║
                ║  3. Delete Product                 ║
                ║  4. Get All Products (Paginated)   ║
                ║  5. Get Product by ID              ║
                ║  0. Exit                           ║
                ╚════════════════════════════════════╝
                """;
        System.out.println(menu);
    }

    // Get menu option with validation
    public int getMenuOption() {
        int option;
        do {
            try {
                System.out.print("Enter an option (0-5): ");
                option = Integer.parseInt(scanner.nextLine());
                if (option < 0 || option > 5) {
                    System.out.println("⚠ Please enter a number between 0 and 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a number.");
                option = -1;
            }
        } while (option < 0 || option > 5);

        return option;
    }

    // Get product name input with validation
    public String getProductName() {
        String name;
        do {
            System.out.print("Enter Product Name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("⚠ Product name cannot be empty!");
            } else if (name.length() < 2) {
                System.out.println("⚠ Product name must be at least 2 characters!");
            }
        } while (name.isEmpty() || name.length() < 2);

        return name;
    }

    // Get product price input with validation
    public double getProductPrice() {
        double price;
        do {
            try {
                System.out.print("Enter Product Price: ");
                price = Double.parseDouble(scanner.nextLine());
                if (price <= 0) {
                    System.out.println("⚠ Price must be greater than 0!");
                } else if (price > 1000000) {
                    System.out.println("⚠ Price cannot exceed 1,000,000!");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
                price = -1;
            }
        } while (true);

        return price;
    }

    // Get product ID input with validation
    public int getProductId() {
        int id;
        do {
            try {
                System.out.print("Enter Product ID: ");
                id = Integer.parseInt(scanner.nextLine());
                if (id <= 0) {
                    System.out.println("⚠ ID must be greater than 0!");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
                id = -1;
            }
        } while (true);

        return id;
    }

    // Get pagination offset with validation
    public int getOffset() {
        int offset;
        do {
            try {
                System.out.print("Enter offset (starting position, e.g., 0): ");
                offset = Integer.parseInt(scanner.nextLine());
                if (offset < 0) {
                    System.out.println("⚠ Offset cannot be negative!");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
                offset = -1;
            }
        } while (true);

        return offset;
    }

    // Get pagination limit with validation
    public int getLimit() {
        int limit;
        do {
            try {
                System.out.print("Enter limit (number of items per page, e.g., 5): ");
                limit = Integer.parseInt(scanner.nextLine());
                if (limit <= 0) {
                    System.out.println("⚠ Limit must be greater than 0!");
                } else if (limit > 100) {
                    System.out.println("⚠ Limit cannot exceed 100!");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("✗ Invalid input! Please enter a valid number.");
                limit = -1;
            }
        } while (true);

        return limit;
    }

    // Display all products in a table with pagination info
    public void displayProducts(List<Product> products, int offset, int limit, int total) {
        if (products.isEmpty()) {
            System.out.println("\n⚠ No products found.\n");
            return;
        }

        Table table = new Table(3, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);

        table.addCell("       PRODUCT LIST       ", 3);
        table.addCell("  ID  ");
        table.addCell("  Name  ");
        table.addCell("  Price  ");

        for (Product product : products) {
            table.addCell("  " + product.getId() + "  ");
            table.addCell("  " + product.getName() + "  ");
            table.addCell("  $" + String.format("%.2f", product.getPrice()) + "  ");
        }

        System.out.println(table.render());

        int showing = Math.min(offset + limit, total);
        System.out.println("Showing " + (offset + 1) + " - " + showing + " of " + total + " products\n");
    }

    // Display single product
    public void displayProduct(Product product) {
        Table table = new Table(3, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);

        table.addCell("       PRODUCT DETAIL       ", 3);
        table.addCell("  ID  ");
        table.addCell("  Name  ");
        table.addCell("  Price  ");

        table.addCell("  " + product.getId() + "  ");
        table.addCell("  " + product.getName() + "  ");
        table.addCell("  $" + String.format("%.2f", product.getPrice()) + "  ");

        System.out.println(table.render());
    }

    // Display success message
    public void displaySuccess(String message) {
        System.out.println("\n✓ " + message + "\n");
    }

    // Display error message
    public void displayError(String message) {
        System.out.println("\n✗ " + message + "\n");
    }

    // Display exit message
    public void displayExitMessage() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║   Thank you for using our system!  ║");
        System.out.println("╚════════════════════════════════════╝\n");
    }
}
