package exercise.CRUD;

import exercise.InvalidProductException;
import exercise.MVC.ProductController;
import exercise.MVC.ProductNotFoundException;
import exercise.MVC.ProductView;
import exercise.ProductService;

public class ProductAppMain {

    public static void main(String[] args) {
        // Initialize Service Layer
        ProductService productService = new ProductServiceIMPL();

        // Initialize Controller Layer
        ProductController productController = new ProductController(productService);

        // Initialize View Layer
        ProductView productView = new ProductView();

        // Application loop
        while (true) {
            productView.displayMenu();
            int option = productView.getMenuOption();

            if (option == 0) {
                productView.displayExitMessage();
                System.exit(0);
            }

            try {
                switch (option) {
                    case 1 -> {
                        // Create Product
                        System.out.println("\n=== [ CREATE PRODUCT ] ===");
                        String name = productView.getProductName();
                        double price = productView.getProductPrice();

                        Product newProduct = new Product(name, price);
                        productController.createProduct(newProduct);
                    }

                    case 2 -> {
                        // Update Product
                        System.out.println("\n=== [ UPDATE PRODUCT ] ===");
                        int updateId = productView.getProductId();

                        // Get existing product first
                        Product existingProduct = productController.getProductById(updateId);
                        productView.displayProduct(existingProduct);

                        System.out.println("\nEnter new details:");
                        String newName = productView.getProductName();
                        double newPrice = productView.getProductPrice();

                        Product updatedProduct = new Product(newName, newPrice);
                        updatedProduct.setId(updateId);

                        productController.updateProduct(updateId, updatedProduct);
                    }

                    case 3 -> {
                        // Delete Product
                        System.out.println("\n=== [ DELETE PRODUCT ] ===");
                        int deleteId = productView.getProductId();
                        productController.deleteProduct(deleteId);
                    }

                    case 4 -> {
                        // Get All Products with Pagination
                        System.out.println("\n=== [ ALL PRODUCTS (PAGINATED) ] ===");
                        int offset = productView.getOffset();
                        int limit = productView.getLimit();

                        var products = productController.getAllProducts(offset, limit);
                        int total = productController.getTotalProducts();

                        productView.displayProducts(products, offset, limit, total);
                    }

                    case 5 -> {
                        // Get Product by ID
                        System.out.println("\n=== [ GET PRODUCT BY ID ] ===");
                        int id = productView.getProductId();

                        Product product = productController.getProductById(id);
                        productView.displayProduct(product);
                    }

                    default -> productView.displayError("Invalid option!");
                }

            } catch (ProductNotFoundException e) {
                productView.displayError("Product not found: " + e.getMessage());
            } catch (InvalidProductException e) {
                productView.displayError("Invalid product: " + e.getMessage());
            } catch (Exception e) {
                productView.displayError("An error occurred: " + e.getMessage());
            }

            System.out.println("\n" + "=".repeat(50) + "\n");
        }
    }
}