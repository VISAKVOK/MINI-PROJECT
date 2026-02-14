package exercise.CRUD;

import exercise.ProductService;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;
import java.util.Scanner;

public class ProductApp {

    private static ProductService productService = new ProductServiceIMPL();
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String menu = """
                ===== [ Product Management ]====
                        1.Create Product
                        2.Update Product
                        3.Delete Product
                        4.Get All Products
                        5.Get product by ID
                        0.Exit
                """;
        System.out.println();
        while (true){
            System.out.println(menu);

            int option;

            do {
                try{
                    System.out.print("Enter an option: ");
                    option = Integer.parseInt(input.nextLine());
                }catch (NumberFormatException e){
                    System.out.println("Error " + e.getMessage());
                    option = -1;
                }
            }
            while (option < 0 || option > 5);

            // It different from
            if (option == 0 ) System.exit(0);

            switch (option){
                case 1 -> {
                    System.out.println("=== [Create Product ] ===");
                    System.out.print("Input Name: ");
                    String name = input.nextLine();

                    System.out.print("Input the price: ");
                    double price = Double.parseDouble(input.nextLine());
                    Product newproduct = new Product(name , price);
                    productService.createProduct(newproduct);

                }
                case 2 -> {
                    System.out.println("=== [Update Product ] ===");
                    System.out.print("Enter the Product ID: ");
                    int id = Integer.parseInt(input.nextLine());

                    Product existProduct = productService.getProductById(id);
                    existProduct.setId(id);
                    System.out.println("Enter your name: ");
                    existProduct.setName(input.nextLine());
                    System.out.println("Enter new price: ");
                    existProduct.setPrice(Double.parseDouble(input.nextLine()));

                    productService.UpdateProductById(id , existProduct);

                }
                case 3 -> {
                    System.out.println("=== [Delete Product ] ===");
                    System.out.print("Enter the Product: ");
                    int id = Integer.parseInt(input.nextLine());

                    productService.DeleteProductById(id);



                }
                case 4 -> {
                    List<Product> products = productService.getAllProducts();

                    Table table = new Table(3 , BorderStyle.UNICODE_BOX);

                    table.addCell("       User Detail     " , 3);
                    table.addCell("  ID  ");
                    table.addCell("  Name  ");
                    table.addCell("  Price  ");

                    for (Product pro : products){
                        table.addCell("  "+pro.getId().toString()+ "  ");
                        table.addCell("  " + pro.getName()+ "  ");
                        table.addCell("  " + pro.getPrice().toString() + "  ");
                    }
                    System.out.println(table.render());
                }
                case 5 -> {
                    System.out.println("=== [[ Product Detail ]] ===");
                    System.out.print("Enter Id to get Product: ");
                    int id = Integer.parseInt(input.nextLine());
                    Product product = productService.getProductById(id);

                    //System.out.println(product);
                    Table table = new Table(3, BorderStyle.UNICODE_BOX);
                    table.addCell("       Get Product By ID     " , 3);
                    table.addCell("  ID  ");
                    table.addCell("  Name  ");
                    table.addCell("   Price  ");

                    table.addCell("  " + product.getId().toString());
                    table.addCell("  " +product.getName().toString());
                    table.addCell("     " +product.getPrice().toString());


                    System.out.println(table.render());
                }
                default -> System.out.println("[!] Invalid option!.");

            }

        }

    }
}

