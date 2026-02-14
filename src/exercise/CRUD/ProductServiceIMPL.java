package exercise.CRUD;

import exercise.ProductService;

import java.util.ArrayList;
import java.util.List;


public class ProductServiceIMPL implements ProductService {
    List<Product> products = new ArrayList<>(){{
        add(new Product("Coca" , 1.5));
        add(new Product("Sting", 3.2));
        add(new Product("ABC" , 1.9));

    }};

    @Override
    public void createProduct(Product product) {
        products.add(product);
    }

    @Override
    public void UpdateProductById(Integer id, Product product) {
        for (int i = 0; i < products.size(); i++){
            if (products.get(i).getId().equals(id)){
                products.set(i, product);
                break;
            }
        }

    }

    @Override
    public void DeleteProductById(Integer id) {
        for (int i = 0 ; i < products.size(); i++){
            if (products.get(i).getId().equals(id)){
                products.remove(i);
                break;
            }
        }
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public Product getProductById(Integer id){
        for (Product product : products){
            if (product.getId().equals(id)){
                return product;
            }
        }
        return null;
    }
    @Override
    public boolean checkIfProductExit(Integer id){
        for (Product pro : products){
            if (pro.getId().equals(id)) {

                return true;
            }

        }
        return false;
    }
}


