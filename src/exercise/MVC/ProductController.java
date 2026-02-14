package exercise.MVC;

import exercise.InvalidProductException;
import exercise.CRUD.Product;
import exercise.ProductService;

import java.util.List;

public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Create Product with validation
    public void createProduct(Product product) throws InvalidProductException {
        try {
            validateProduct(product);
            productService.createProduct(product);
            System.out.println("✓ Product created successfully!");
        } catch (InvalidProductException e) {
            System.out.println("✗ Error creating product: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("✗ Unexpected error: " + e.getMessage());
            throw new RuntimeException("Failed to create product", e);
        }
    }

    // Update Product with validation and exception handling
    public void updateProduct(Integer id, Product product) throws ProductNotFoundException, InvalidProductException {
        try {
            if (!productService.checkIfProductExit(id)) {
                throw new ProductNotFoundException("Product with ID " + id + " not found!");
            }
            validateProduct(product);
            productService.UpdateProductById(id, product);
            System.out.println("✓ Product updated successfully!");
        } catch (ProductNotFoundException | InvalidProductException e) {
            System.out.println("✗ Error updating product: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("✗ Unexpected error: " + e.getMessage());
            throw new RuntimeException("Failed to update product", e);
        }
    }

    // Delete Product with exception handling
    public void deleteProduct(Integer id) throws ProductNotFoundException {
        try {
            if (!productService.checkIfProductExit(id)) {
                throw new ProductNotFoundException("Product with ID " + id + " not found!");
            }
            productService.DeleteProductById(id);
            System.out.println("✓ Product deleted successfully!");
        } catch (ProductNotFoundException e) {
            System.out.println("✗ Error deleting product: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("✗ Unexpected error: " + e.getMessage());
            throw new RuntimeException("Failed to delete product", e);
        }
    }

    // Get all products with pagination
    public List<Product> getAllProducts(int offset, int limit) {
        try {
            List<Product> allProducts = productService.getAllProducts();

            // Calculate pagination
            int startIndex = offset;
            int endIndex = Math.min(offset + limit, allProducts.size());

            if (startIndex >= allProducts.size()) {
                System.out.println("⚠ No products found at this offset.");
                return List.of();
            }

            return allProducts.subList(startIndex, endIndex);
        } catch (Exception e) {
            System.out.println("✗ Error retrieving products: " + e.getMessage());
            throw new RuntimeException("Failed to get products", e);
        }
    }

    // Get product by ID with exception handling
    public Product getProductById(Integer id) throws ProductNotFoundException {
        try {
            if (!productService.checkIfProductExit(id)) {
                throw new ProductNotFoundException("Product with ID " + id + " not found!");
            }
            return productService.getProductById(id);
        } catch (ProductNotFoundException e) {
            System.out.println("✗ Error: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.out.println("✗ Unexpected error: " + e.getMessage());
            throw new RuntimeException("Failed to get product", e);
        }
    }

    // Get total count of products
    public int getTotalProducts() {
        return productService.getAllProducts().size();
    }

    // Input validation method
    private void validateProduct(Product product) throws InvalidProductException {
        if (product == null) {
            throw new InvalidProductException("Product cannot be null!");
        }

        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new InvalidProductException("Product name cannot be empty!");
        }

        if (product.getName().length() < 2) {
            throw new InvalidProductException("Product name must be at least 2 characters long!");
        }

        if (product.getPrice() == null) {
            throw new InvalidProductException("Product price cannot be null!");
        }

        if (product.getPrice() <= 0) {
            throw new InvalidProductException("Product price must be greater than 0!");
        }

        if (product.getPrice() > 1000000) {
            throw new InvalidProductException("Product price cannot exceed 1,000,000!");
        }
    }
}
