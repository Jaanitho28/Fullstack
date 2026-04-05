package GestionProductos.Main.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import GestionProductos.Main.Models.ProductModel;
import GestionProductos.Main.Repositories.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
     
    public List<ProductModel> getAlls() {
        try{
            return productRepository.getAllProducts();
        }catch(Exception e){
            throw new RuntimeException("Error al obtener todos los productos: " + e.getMessage());
        }
    }

    public ProductModel saveProduct( ProductModel product) {
        try {
            return productRepository.save(product);
        } catch (Exception e) {
            throw new RuntimeException("Error al guardar el producto: "+ e.getMessage());
        }
    }

    public boolean deleteProductByName(String name) {
        try {
            return productRepository.deleteProductByName(name);
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar el producto: "+ e.getMessage()); 
        }
    }
}


