package GestionProductos.Main.Repositories;

import org.springframework.stereotype.Repository;

import GestionProductos.Main.Models.ProductModel;

import java.util.ArrayList;
import java.util.List;



@Repository
public class ProductRepository {
    private final List<ProductModel> productList = new ArrayList<>();
    private int nextId = 1;

    public ProductRepository(){
   
        productList.add(ProductModel.builder()
            .id(nextId++)
            .nombre("Alicia en el pais de las maravillas")
            .categoria("Aventuras")
            .precio(12900)
            .build());
        
        productList.add(ProductModel.builder()
            .id(nextId++)
            .nombre("Batman y el Joker")
            .categoria("Comic")
            .precio(11000)
            .build());
    }

    public List<ProductModel> getAllProducts(){
        return productList; 
    }

    public ProductModel save(ProductModel newProduct) {
        newProduct.setId(nextId++);
        productList.add(newProduct);
        return newProduct;
    }

    public boolean deleteProductByName(String nombre) {
        return productList.removeIf(product -> product.getNombre().equalsIgnoreCase(nombre));
    }
}
