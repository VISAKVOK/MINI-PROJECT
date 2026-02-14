package exercise;

import exercise.CRUD.Product;

import java.util.List;
public interface ProductService {

    void createProduct(Product product);
    void UpdateProductById(Integer id, Product product);
    void DeleteProductById(Integer id);

    List<Product> getAllProducts();
    Product getProductById(Integer id);

    boolean checkIfProductExit(Integer id);
}


