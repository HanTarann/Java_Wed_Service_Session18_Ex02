package ra.edu.service;

import ra.edu.model.dto.request.ProductRequest;
import ra.edu.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAll();

    Product getById(Long id);

    Product create(ProductRequest request);

    Product update(Long id, ProductRequest request);

    void delete(Long id);
}