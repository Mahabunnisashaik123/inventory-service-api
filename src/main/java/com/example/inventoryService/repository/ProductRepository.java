package com.example.inventoryService.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.example.inventoryService.document.ProductDocument;
import java.util.Optional;

@Repository
public interface ProductRepository extends MongoRepository<ProductDocument, String> {

    Optional<ProductDocument> findByName(String name);
    
    Optional<ProductDocument> findByNameAndCategory(String name, String category);

    boolean existsByName(String name);
}
