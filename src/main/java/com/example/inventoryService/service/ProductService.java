package com.example.inventoryService.service;
import java.util.List;

import com.example.inventoryService.dto.ProductRequest;
import com.example.inventoryService.dto.ProductResponse;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    ProductResponse getProductById(String id);

    List<ProductResponse> getAllProducts();

    ProductResponse updateProduct(String id, ProductRequest request);

    ProductResponse patchProduct(String id, ProductRequest request);

    String deleteProduct(String id);
}
